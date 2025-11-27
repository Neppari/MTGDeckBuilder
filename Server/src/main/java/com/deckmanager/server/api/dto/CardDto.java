package com.deckmanager.server.api.dto;

import com.deckmanager.server.database.models.CardModel;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * Represents a subset of Scryfall's Card response tailored for the API needs.
 *
 * Implemented as an immutable value type: all fields are final and populated
 * via constructor binding. Additional fields may be populated by the backend
 * after deserialization (e.g. MTGJSON price data).
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class CardDto {

    /**
     * Scryfall's card UUID.
     */
    @JsonProperty("id")
    private final String scryfallId;

    private final String name;

    @JsonProperty("mana_cost")
    private final String manaCost;

    @JsonProperty("type_line")
    private final String typeLine;

    @JsonProperty("oracle_text")
    private final String oracleText;

    @JsonProperty("set_name")
    private final String setName;

    private final String rarity;

    @JsonProperty("scryfall_uri")
    private final String scryfallUri;

    private final CardPrices prices;

    @JsonProperty("image_uris")
    private final CardImageUris imageUris;

    /**
     * Additional price information loaded from MTGJSON's AllPricesToday.json
     * file. This is populated by the backend after fetching the card from
     * Scryfall and is not part of Scryfall's own response.
     */
    private MtgjsonPriceSummary mtgjsonPrices;

    @JsonCreator
    public CardDto(@JsonProperty("id") String scryfallId,
                   @JsonProperty("name") String name,
                   @JsonProperty("mana_cost") String manaCost,
                   @JsonProperty("type_line") String typeLine,
                   @JsonProperty("oracle_text") String oracleText,
                   @JsonProperty("set_name") String setName,
                   @JsonProperty("rarity") String rarity,
                   @JsonProperty("scryfall_uri") String scryfallUri,
                   @JsonProperty("prices") CardPrices prices,
                   @JsonProperty("image_uris") CardImageUris imageUris) {
        this.scryfallId = scryfallId;
        this.name = name;
        this.manaCost = manaCost;
        this.typeLine = typeLine;
        this.oracleText = oracleText;
        this.setName = setName;
        this.rarity = rarity;
        this.scryfallUri = scryfallUri;
        this.prices = prices;
        this.imageUris = imageUris;
    }

    public CardDto(CardModel model) {
        this.scryfallId = model.getScryfallId();
        this.name = model.getName();
        this.manaCost = model.getManaCost();
        this.typeLine = model.getTypeLine();
        this.oracleText = model.getOracleText();
        this.setName = model.getSetName();
        this.rarity = model.getRarity();
        this.scryfallUri = model.getScryfallUri();
        this.prices = model.getPrices();
        this.imageUris = model.getImageUris();
    }

    public String getScryfallId() {
        return scryfallId;
    }

    public String getName() {
        return name;
    }

    public String getManaCost() {
        return manaCost;
    }

    public String getTypeLine() {
        return typeLine;
    }

    public String getOracleText() {
        return oracleText;
    }

    public String getSetName() {
        return setName;
    }

    public String getRarity() {
        return rarity;
    }

    public String getScryfallUri() {
        return scryfallUri;
    }

    public CardPrices getPrices() {
        return prices;
    }

    public CardImageUris getImageUris() {
        return imageUris;
    }

    /**
     * Returns additional MTGJSON-based pricing information, if available.
     */
    public MtgjsonPriceSummary getMtgjsonPrices() {
        return mtgjsonPrices;
    }

    /**
     * Attaches MTGJSON price data to this card. This is used by the backend
     * after fetching the card from Scryfall.
     */
    public void setMtgjsonPrices(MtgjsonPriceSummary mtgjsonPrices) {
        this.mtgjsonPrices = mtgjsonPrices;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CardDto card = (CardDto) o;
        return Objects.equals(scryfallId, card.scryfallId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(scryfallId);
    }

    @Override
    public String toString() {
        return "CardDto{" +
                "scryfallId='" + scryfallId + '\'' +
                ", name='" + name + '\'' +
                ", manaCost='" + manaCost + '\'' +
                ", typeLine='" + typeLine + '\'' +
                ", oracleText='" + oracleText + '\'' +
                ", setName='" + setName + '\'' +
                ", rarity='" + rarity + '\'' +
                ", scryfallUri='" + scryfallUri + '\'' +
                ", prices=" + prices +
                ", imageUris=" + imageUris +
                '}';
    }
}
