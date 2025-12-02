package com.deckmanager.server.api.services;

import com.deckmanager.server.api.dto.CardDto;
import com.deckmanager.server.api.endpoints.ScryfallEndpoints;
import com.deckmanager.server.api.services.exception.CardServiceException;
import com.deckmanager.server.database.models.CardModel;
import com.deckmanager.server.database.repository.CardRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClientResponseException;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class CardService {

    private static final Logger LOGGER = LoggerFactory.getLogger(CardService.class);

    private final RestTemplate restTemplate;
    private final CardRepository cardRepository;
    private final MtgjsonPriceService mtgjsonPriceService;
    private final JustTcgPriceService justTcgPriceService;

    public CardService(RestTemplate restTemplate,
                       CardRepository cardRepository,
                       MtgjsonPriceService mtgjsonPriceService,
                       JustTcgPriceService justTcgPriceService) {
        this.restTemplate = restTemplate;
        this.cardRepository = cardRepository;
        this.mtgjsonPriceService = mtgjsonPriceService;
        this.justTcgPriceService = justTcgPriceService;
    }

    /*
     * Creates a new card.
     * @param cardDto The card to be created.
     * @return The created card.
     */
    public CardDto createCard(CardDto cardDto) {
        LOGGER.info("Creating card {}", cardDto);

        CardModel model = new CardModel(cardDto);
        CardModel savedModel = cardRepository.save(model);

        LOGGER.debug("Created card {}", savedModel);
        return new CardDto(savedModel);
    }

    /*
     * Retrieves a card by its exact name.
     * @param exactName The exact name of the card to retrieve.
     * @return The retrieved card.
     */
    public CardDto getCardByExactName(String exactName) {
        LOGGER.debug("Retrieving card with exact name: {}", exactName);

        CardModel existingCard = cardRepository.findByName(exactName);
        if (existingCard != null)
        {
            LOGGER.debug("Found card with id '{}' in local database: {}", exactName, existingCard);
            return new CardDto(existingCard);
        }

        LOGGER.debug("Card with id '{}' not found in local database. Fetching from Scryfall.", exactName);

        return fetchCard(ScryfallEndpoints.CARD_BY_NAME_URL, Map.of("name", exactName),
                "Card not found for name '%s'".formatted(exactName));
    }

    /*
     * Retrieves a card by its ID.
     * @param scryfallId The ID of the card to retrieve.
     * @return The retrieved card.
     */
    public CardDto getCardById(String scryfallId) {

        LOGGER.debug("Looking for card with id '{}' in local database.", scryfallId);
        CardModel existingCard = cardRepository.findByScryfallId(scryfallId);
        if (existingCard != null)
        {
            LOGGER.debug("Found card with id '{}' in local database: {}", scryfallId, existingCard);
            return new CardDto(existingCard);
        }

        LOGGER.debug("Card with id '{}' not found in local database. Fetching from Scryfall.", scryfallId);
        
        return fetchCard(ScryfallEndpoints.CARD_BY_ID_URL, Map.of("id", scryfallId),
            "Card not found for id '%s'".formatted(scryfallId));
    }

    /*
     * Retrieves a random card from Scryfall.
     * @return A randomly selected card.
     */
    public CardDto getRandomCard() {
        try {
            CardDto card = restTemplate.getForObject(ScryfallEndpoints.RANDOM_CARD_URL, CardDto.class);
            return enrichWithExtraPrices(card);
        } catch (HttpClientErrorException ex) {
            if (ex.getStatusCode() == HttpStatus.NOT_FOUND) {
                throw new CardServiceException("Random card not found from Scryfall",
                        HttpStatus.NOT_FOUND, ex);
            }
            LOGGER.error("Failed request to Scryfall (client error): {}", ex.getMessage(), ex);
            throw new CardServiceException("Client error while calling Scryfall",
                    HttpStatus.BAD_GATEWAY, ex);
        } catch (RestClientResponseException ex) {
            LOGGER.error("Failed request to Scryfall (response error): {}", ex.getMessage(), ex);
            throw new CardServiceException("Error while calling Scryfall",
                    HttpStatus.BAD_GATEWAY, ex);
        }
    }

    private CardDto fetchCard(@NonNull String url, @NonNull Map<String, ?> uriVariables, String notFoundMessage) {
        try {
            CardDto card = restTemplate.getForObject(url, CardDto.class, uriVariables);
            return enrichWithExtraPrices(card);
        } catch (HttpClientErrorException ex) {
            if (ex.getStatusCode() == HttpStatus.NOT_FOUND) {
                throw new CardServiceException(notFoundMessage, HttpStatus.NOT_FOUND, ex);
            }
            LOGGER.error("Failed request to Scryfall (client error): {}", ex.getMessage(), ex);
            throw new CardServiceException("Client error while calling Scryfall",
                    HttpStatus.BAD_GATEWAY, ex);
        } catch (RestClientResponseException ex) {
            LOGGER.error("Failed request to Scryfall (response error): {}", ex.getMessage(), ex);
            throw new CardServiceException("Error while calling Scryfall",
                    HttpStatus.BAD_GATEWAY, ex);
        }
    }

    /**
     * Enriches the given card, if any, with additional price information.
     * <p>
     * The lookup order is:
     * <ol>
     *     <li>Try JustTCG (live API) for prices.</li>
     *     <li>If JustTCG is disabled, rate-limited, or otherwise returns no data,
     *     fall back to MTGJSON's local JSON files.</li>
     * </ol>
     */
    private CardDto enrichWithExtraPrices(CardDto card) {
        if (card == null) {
            return null;
        }

        // First try live prices from JustTCG
        var extraPrices = justTcgPriceService.findPricesForScryfallId(card.getScryfallId());

        // Fall back to the existing MTGJSON-based lookup when JustTCG is unavailable
        if (extraPrices == null) {
            extraPrices = mtgjsonPriceService.findPricesForScryfallId(card.getScryfallId());
        }

        card.setMtgjsonPrices(extraPrices);
        return card;
    }

    /*
     * Deletes a card by its Scryfall ID.
     * @param scryfallId The Scryfall ID of the card to be deleted.
     */
    public void deleteCardById(String scryfallId) {
        LOGGER.info("Request to delete card with id '{}'", scryfallId);

        CardModel model = cardRepository.findByScryfallId(scryfallId);
        if (model == null) {
            LOGGER.debug("No card found with id '{}'", scryfallId);
            throw new CardServiceException(
                    "No card found with id '%s'".formatted(scryfallId),
                    HttpStatus.NOT_FOUND);
        }
        cardRepository.delete(model);

        LOGGER.info("Successfully deleted card with id '{}'", scryfallId);
    }
}


