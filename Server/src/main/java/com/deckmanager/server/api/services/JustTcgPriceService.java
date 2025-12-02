package com.deckmanager.server.api.services;

import com.deckmanager.server.api.dto.MtgjsonPriceSummary;
import com.fasterxml.jackson.databind.JsonNode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.math.BigDecimal;
import java.net.URI;
import java.util.List;

/**
 * Service for retrieving card price data from the JustTCG API and mapping it
 * into the existing {@link MtgjsonPriceSummary} model used by the rest of the
 * application.
 * <p>
 * The goal is to keep the external API integration encapsulated here and expose
 * a simple lookup method that can be composed with the existing MTGJSON-based
 * price service. If this service is disabled or encounters errors (including
 * rate limiting), callers can transparently fall back to {@link MtgjsonPriceService}.
 */
@Service
public class JustTcgPriceService {

    private static final Logger LOGGER = LoggerFactory.getLogger(JustTcgPriceService.class);

    private final RestTemplate restTemplate;
    private final String baseUrl;
    private final String apiKey;
    private final boolean enabled;

    public JustTcgPriceService(
            RestTemplate restTemplate,
            @Value("${justtcg.base-url:https://api.justtcg.com/v1}") String baseUrl,
            @Value("${justtcg.api-key:}") String apiKey,
            @Value("${justtcg.enabled:true}") boolean enabled
    ) {
        this.restTemplate = restTemplate;
        this.baseUrl = baseUrl;
        this.apiKey = apiKey;
        this.enabled = enabled && apiKey != null && !apiKey.isBlank();

        if (!this.enabled) {
            LOGGER.info("JustTCG price integration is disabled (missing API key or justtcg.enabled=false).");
        } else {
            LOGGER.info("JustTCG price integration is enabled with base URL '{}'.", this.baseUrl);
        }
    }

    /**
     * Fetches price information for a card using its Scryfall ID via the
     * JustTCG {@code /cards} endpoint.
     * <p>
     * The JustTCG response structure is described in their documentation:
     * see https://justtcg.com/docs#cards-endpoint for details.
     * <p>
     * For now we derive a single representative paper price from the variants
     * array (the lowest variant price in USD) and map it into the
     * {@code paperTcgplayer} field of {@link MtgjsonPriceSummary}. Other
     * reseller-specific fields are left {@code null}.
     *
     * @param scryfallId Scryfall UUID of the card.
     * @return A mapped {@link MtgjsonPriceSummary}, or {@code null} if the
     * integration is disabled, the card is not found, or no prices are available.
     */
    public MtgjsonPriceSummary findPricesForScryfallId(String scryfallId) {
        if (!enabled) {
            return null;
        }
        if (scryfallId == null || scryfallId.isBlank()) {
            return null;
        }

        try {
            URI uri = UriComponentsBuilder
                    .fromHttpUrl(baseUrl)
                    .path("/cards")
                    .queryParam("scryfallId", scryfallId)
                    .build(true)
                    .toUri();

            HttpHeaders headers = new HttpHeaders();
            headers.setAccept(List.of(MediaType.APPLICATION_JSON));
            // Header name is case-insensitive; docs use `x-api-key`.
            headers.set("X-API-Key", apiKey);

            HttpEntity<Void> request = new HttpEntity<>(headers);

            ResponseEntity<JsonNode> response =
                    restTemplate.exchange(uri, HttpMethod.GET, request, JsonNode.class);

            if (!response.getStatusCode().is2xxSuccessful()) {
                LOGGER.warn("JustTCG returned non-success status {} for Scryfall id {}",
                        response.getStatusCode(), scryfallId);
                return null;
            }

            JsonNode body = response.getBody();
            if (body == null) {
                LOGGER.warn("JustTCG returned empty body for Scryfall id {}", scryfallId);
                return null;
            }

            JsonNode dataNode = body.path("data");
            if (!dataNode.isArray() || dataNode.isEmpty()) {
                LOGGER.debug("JustTCG returned no card data for Scryfall id {}", scryfallId);
                return null;
            }

            BigDecimal lowestPrice = extractLowestVariantPrice(dataNode);
            if (lowestPrice == null) {
                LOGGER.debug("JustTCG returned card data without variant prices for Scryfall id {}", scryfallId);
                return null;
            }

            // Map JustTCG's aggregate price into the existing summary type.
            return new MtgjsonPriceSummary(
                    lowestPrice, // paperTcgplayer
                    null,        // paperCardmarket
                    null,        // paperCardkingdom
                    null         // mtgoCardhoarder
            );
        } catch (HttpClientErrorException ex) {
            if (ex.getStatusCode().value() == 429) {
                LOGGER.warn("JustTCG rate limit exceeded while fetching prices for Scryfall id {}. " +
                                "Falling back to MTGJSON price data if available.",
                        scryfallId);
            } else if (ex.getStatusCode().is4xxClientError()) {
                LOGGER.warn("JustTCG client error {} while fetching prices for Scryfall id {}: {}",
                        ex.getStatusCode(), scryfallId, ex.getMessage());
            } else {
                LOGGER.error("JustTCG HTTP error while fetching prices for Scryfall id {}", scryfallId, ex);
            }
            return null;
        } catch (HttpMessageNotReadableException ex) {
            LOGGER.error("Failed to parse JustTCG response for Scryfall id {}", scryfallId, ex);
            return null;
        } catch (RestClientException ex) {
            LOGGER.error("Error while calling JustTCG for Scryfall id {}", scryfallId, ex);
            return null;
        } catch (Exception ex) {
            LOGGER.error("Unexpected error while processing JustTCG response for Scryfall id {}", scryfallId, ex);
            return null;
        }
    }

    /**
     * Walks the "data" array of card objects from JustTCG and finds the lowest
     * variant.price value across all variants of all returned cards.
     */
    private BigDecimal extractLowestVariantPrice(JsonNode dataNode) {
        BigDecimal lowest = null;

        for (JsonNode cardNode : dataNode) {
            if (!cardNode.isObject()) {
                continue;
            }
            JsonNode variantsNode = cardNode.path("variants");
            if (!variantsNode.isArray()) {
                continue;
            }
            for (JsonNode variantNode : variantsNode) {
                if (!variantNode.isObject()) {
                    continue;
                }
                JsonNode priceNode = variantNode.path("price");
                if (priceNode != null && priceNode.isNumber()) {
                    BigDecimal price = priceNode.decimalValue();
                    if (lowest == null || price.compareTo(lowest) < 0) {
                        lowest = price;
                    }
                }
            }
        }

        return lowest;
    }
}

