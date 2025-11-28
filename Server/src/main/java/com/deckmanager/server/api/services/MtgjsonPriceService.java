package com.deckmanager.server.api.services;

import com.deckmanager.server.api.dto.MtgjsonPriceSummary;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Service responsible for loading MTGJSON's AllPricesToday.json file and
 * exposing a simple lookup API for the rest of the backend.
 *
 * The underlying file is documented by MTGJSON's Price Formats data model:
 * see mtgjson.com/data-models/price/price-formats/ for details.
 *
 * This service also loads AllPrintings.json to create a mapping from Scryfall IDs
 * to MTGJSON UUIDs, since AllPricesToday.json uses MTGJSON UUIDs as keys.
 */
@Service
public class MtgjsonPriceService {

    private static final Logger LOGGER = LoggerFactory.getLogger(MtgjsonPriceService.class);

    private final ObjectMapper objectMapper;
    private final String allPricesTodayPath;
    private final String allPrintingsPath;

    /**
     * Cached mapping of card UUID (as used in AllPricesToday.json) to a
     * lightweight price summary object.
     */
    private final Map<String, MtgjsonPriceSummary> pricesByCardId = new ConcurrentHashMap<>();

    /**
     * Mapping from Scryfall ID to MTGJSON UUID, used to convert Scryfall IDs
     * to the UUID format used in AllPricesToday.json.
     */
    private final Map<String, String> scryfallIdToUuid = new ConcurrentHashMap<>();

    public MtgjsonPriceService(
            ObjectMapper objectMapper,
            @Value("${mtgjson.all-prices-today-path:../PriceData/AllPricesToday.json}")
            String allPricesTodayPath,
            @Value("${mtgjson.all-printings-path:../PriceData/AllPrintings.json}")
            String allPrintingsPath
    ) {
        this.objectMapper = objectMapper;
        this.allPricesTodayPath = allPricesTodayPath;
        this.allPrintingsPath = allPrintingsPath;

        loadIdMapping();
        loadPrices();
    }

    /**
     * Lookup helper for other services using MTGJSON UUID directly.
     *
     * @param cardId The card UUID key as used in AllPricesToday.json (MTGJSON UUID).
     * @return A price summary for the card, or {@code null} if none is present.
     */
    public MtgjsonPriceSummary findPricesForCard(String cardId) {
        if (cardId == null) {
            return null;
        }
        return pricesByCardId.get(cardId);
    }

    /**
     * Lookup helper for other services using Scryfall ID.
     * This method converts the Scryfall ID to MTGJSON UUID using the mapping
     * from AllPrintings.json, then looks up the price.
     *
     * @param scryfallId The Scryfall card UUID.
     * @return A price summary for the card, or {@code null} if none is present.
     */
    public MtgjsonPriceSummary findPricesForScryfallId(String scryfallId) {
        if (scryfallId == null) {
            return null;
        }
        String mtgjsonUuid = scryfallIdToUuid.get(scryfallId);
        if (mtgjsonUuid == null) {
            return null;
        }
        return pricesByCardId.get(mtgjsonUuid);
    }

    /**
     * Loads the mapping from Scryfall ID to MTGJSON UUID from AllPrintings.json.
     * This mapping is used to convert Scryfall IDs to the UUID format used
     * in AllPricesToday.json.
     *
     * The AllPrintings.json structure is:
     * {
     *   "data": {
     *     "SET_CODE": {
     *       "cards": [
     *         {
     *           "identifiers": {
     *             "uuid": "mtgjson-uuid",
     *             "scryfallId": "scryfall-uuid"
     *           }
     *         }
     *       ]
     *     }
     *   }
     * }
     */
    private void loadIdMapping() {
        Path path = Paths.get(allPrintingsPath);
        
        if (!Files.exists(path)) {
            LOGGER.warn("MTGJSON AllPrintings file not found at '{}'; Scryfall ID to UUID mapping will be disabled.",
                    allPrintingsPath);
            return;
        }

        LOGGER.info("Loading MTGJSON ID mapping from '{}'", allPrintingsPath);

        try (InputStream in = Files.newInputStream(path)) {
            JsonNode root = objectMapper.readTree(in);
            JsonNode dataNode = root.path("data");
            if (!dataNode.isObject()) {
                LOGGER.warn("Unexpected AllPrintings.json structure: 'data' node missing or not an object");
                return;
            }

            int count = 0;
            Iterator<String> setCodes = dataNode.fieldNames();

            while (setCodes.hasNext()) {
                String setCode = setCodes.next();
                JsonNode setNode = dataNode.get(setCode);
                JsonNode cardsNode = setNode.path("cards");

                if (!cardsNode.isArray()) {
                    continue;
                }

                for (JsonNode cardNode : cardsNode) {
                    if (!cardNode.isObject()) {
                        continue;
                    }
                    
                    JsonNode identifiersNode = cardNode.path("identifiers");
                    if (!identifiersNode.isObject()) {
                        continue;
                    }

                    // Check for uuid in identifiers first, then at card level
                    JsonNode uuidNode = identifiersNode.path("uuid");
                    if (uuidNode.isMissingNode()) {
                        uuidNode = cardNode.path("uuid");
                    }
                    JsonNode scryfallIdNode = identifiersNode.path("scryfallId");

                    if (uuidNode.isMissingNode() || scryfallIdNode.isMissingNode()) {
                        continue;
                    }

                    if (!uuidNode.isTextual() || !scryfallIdNode.isTextual()) {
                        continue;
                    }

                    String uuid = uuidNode.asText();
                    String scryfallId = scryfallIdNode.asText();
                    if (!uuid.isEmpty() && !scryfallId.isEmpty()) {
                        scryfallIdToUuid.put(scryfallId, uuid);
                        count++;
                    }
                }
            }
            
            LOGGER.info("Loaded {} Scryfall ID to MTGJSON UUID mappings", count);
            if (count == 0) {
                LOGGER.warn("No mappings were loaded from AllPrintings.json. This may indicate a structural issue with the file.");
            }
        } catch (IOException e) {
            LOGGER.error("Failed to load MTGJSON AllPrintings from '{}'", allPrintingsPath, e);
        } catch (Exception e) {
            LOGGER.error("Unexpected error while loading MTGJSON AllPrintings from '{}'", allPrintingsPath, e);
        }
    }

    private void loadPrices() {
        Path path = Paths.get(allPricesTodayPath);
        if (!Files.exists(path)) {
            LOGGER.warn("MTGJSON AllPricesToday file not found at '{}'; additional price lookup will be disabled.",
                    allPricesTodayPath);
            return;
        }

        LOGGER.info("Loading MTGJSON prices from '{}'", allPricesTodayPath);

        try (InputStream in = Files.newInputStream(path)) {
            JsonNode root = objectMapper.readTree(in);
            JsonNode dataNode = root.path("data");
            if (!dataNode.isObject()) {
                LOGGER.warn("Unexpected AllPricesToday.json structure: 'data' node missing or not an object");
                return;
            }

            Iterator<String> cardIds = dataNode.fieldNames();
            int count = 0;

            while (cardIds.hasNext()) {
                String cardId = cardIds.next();
                JsonNode priceFormatsNode = dataNode.get(cardId);
                MtgjsonPriceSummary summary = extractSummary(priceFormatsNode);
                if (summary != null) {
                    pricesByCardId.put(cardId, summary);
                    count++;
                }
            }

            LOGGER.info("Loaded MTGJSON price summaries for {} cards", count);
        } catch (IOException e) {
            LOGGER.error("Failed to load MTGJSON AllPricesToday from '{}'", allPricesTodayPath, e);
        }
    }

    /**
     * Extracts a small, backend-friendly summary of the MTGJSON price data for
     * a single card.
     *
     * The underlying format for each entry in AllPricesToday.json is a
     * PriceFormats object, where:
     * - mtgo:  Record<'cardhoarder', PriceList>
     * - paper: Record<'cardkingdom' | 'cardmarket' | 'cardsphere' | 'tcgplayer', PriceList>
     *
     * See: https://mtgjson.com/data-models/price/price-formats/ for the
     * structure of PriceFormats and PriceList. This implementation focuses
     * on retail "normal" prices for the most common providers.
     */
    private MtgjsonPriceSummary extractSummary(JsonNode priceFormatsNode) {
        if (priceFormatsNode == null || !priceFormatsNode.isObject()) {
            return null;
        }

        BigDecimal paperTcgplayer = extractLatestRetailNormal(priceFormatsNode.path("paper").path("tcgplayer"));
        BigDecimal paperCardmarket = extractLatestRetailNormal(priceFormatsNode.path("paper").path("cardmarket"));
        BigDecimal paperCardkingdom = extractLatestRetailNormal(priceFormatsNode.path("paper").path("cardkingdom"));
        BigDecimal mtgoCardhoarder = extractLatestRetailNormal(priceFormatsNode.path("mtgo").path("cardhoarder"));

        if (paperTcgplayer == null &&
                paperCardmarket == null &&
                paperCardkingdom == null &&
                mtgoCardhoarder == null) {
            return null;
        }

        return new MtgjsonPriceSummary(
                paperTcgplayer,
                paperCardmarket,
                paperCardkingdom,
                mtgoCardhoarder
        );
    }

    /**
     * Given a provider node (e.g. "paper" -> "tcgplayer"), drill into its
     * PriceList and return the latest retail "normal" price.
     */
    private BigDecimal extractLatestRetailNormal(JsonNode providerNode) {
        if (providerNode == null || !providerNode.isObject()) {
            return null;
        }

        JsonNode retailNode = providerNode.path("retail");
        if (!retailNode.isObject()) {
            return null;
        }

        JsonNode normalNode = retailNode.path("normal");
        if (!normalNode.isObject()) {
            return null;
        }

        Iterator<String> dates = normalNode.fieldNames();
        if (!dates.hasNext()) {
            return null;
        }

        // AllPricesToday.json typically only has a single date (today), but
        // we still pick the lexicographically latest date just in case.
        String latestDate = null;
        while (dates.hasNext()) {
            String current = dates.next();
            if (latestDate == null || current.compareTo(latestDate) > 0) {
                latestDate = current;
            }
        }

        if (latestDate == null) {
            return null;
        }

        JsonNode priceNode = normalNode.get(latestDate);
        if (priceNode == null || !priceNode.isNumber()) {
            return null;
        }
        return priceNode.decimalValue();
    }
}


