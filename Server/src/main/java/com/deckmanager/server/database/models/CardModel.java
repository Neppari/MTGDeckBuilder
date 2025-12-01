package com.deckmanager.server.database.models;

import com.deckmanager.server.api.dto.CardDto;
import com.deckmanager.server.api.dto.CardImageUris;
import com.deckmanager.server.api.dto.CardPrices;
import com.deckmanager.server.database.models.converters.CardImageUrisConverter;
import com.deckmanager.server.database.models.converters.CardPricesConverter;

import jakarta.persistence.*;

/*
 * Represents a card entity in the database.
 */
@Entity
@Table(name = "cards")
public class CardModel {

    @Id
    @Column(updatable = false, nullable = false)
    private String scryfallId;

    private String name;
    private String typeLine;
    private String setName;

    @Column(columnDefinition = "TEXT")
    private String oracleText;

    private String scryfallUri;
    private String rarity;
    private String manaCost;

    @Column(columnDefinition = "TEXT")
    @Convert(converter = CardPricesConverter.class)
    private CardPrices prices = null;

    @Column(columnDefinition = "TEXT")
    @Convert(converter = CardImageUrisConverter.class)
    private CardImageUris imageUris = null;

    public CardModel() { }

    public CardModel(CardDto dto) {
        this.scryfallId = dto.getScryfallId();
        this.name = dto.getName();
        this.manaCost = dto.getManaCost();
        this.typeLine = dto.getTypeLine();
        this.oracleText = dto.getOracleText();
        this.setName = dto.getSetName();
        this.rarity = dto.getRarity();
        this.scryfallUri = dto.getScryfallUri();
        this.prices = dto.getPrices();
        this.imageUris = dto.getImageUris();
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

    public String getName() {
        return name;
    }

    public String getScryfallId() {
        return scryfallId;
    }
}