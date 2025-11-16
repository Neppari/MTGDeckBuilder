package com.deckmanager.api.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * Represents a subset of Scryfall's Card response tailored for the API needs.
 *
 * Implemented as an immutable value type: all fields are final and populated
 * via constructor binding.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Card {

    /**
     * Scryfall's card UUID.
     */
    private final String id;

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

    @JsonCreator
    public Card(@JsonProperty("id") String id,
                @JsonProperty("name") String name,
                @JsonProperty("mana_cost") String manaCost,
                @JsonProperty("type_line") String typeLine,
                @JsonProperty("oracle_text") String oracleText,
                @JsonProperty("set_name") String setName,
                @JsonProperty("rarity") String rarity,
                @JsonProperty("scryfall_uri") String scryfallUri,
                @JsonProperty("prices") CardPrices prices,
                @JsonProperty("image_uris") CardImageUris imageUris) {
        this.id = id;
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

    public String getId() {
        return id;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Card card = (Card) o;
        return Objects.equals(id, card.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
