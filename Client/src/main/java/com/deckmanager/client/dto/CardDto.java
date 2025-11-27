package com.deckmanager.client.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;
import java.util.UUID;

/**
 * Mirrors the server-side CardDto so that the Client service can
 * deserialize the enriched card JSON (Scryfall data + MTGJSON prices)
 * returned by the Server module.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class CardDto {

    private UUID id;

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
     * file by the Server.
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

    @JsonIgnore
    public UUID getId() {
        return id;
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

    public MtgjsonPriceSummary getMtgjsonPrices() {
        return mtgjsonPrices;
    }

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
 