package com.deckmanager.server.database.models;

import java.util.UUID;
import jakarta.persistence.*;

@Entity
@Table(name = "card")
public class CardModel {

    @Id
    @GeneratedValue
    @Column(updatable = false, nullable = false)
    private UUID id;

    private String scryfallId;

    private String cardName;

    @ManyToOne
    @JoinColumn(name = "deck_id")
    private DeckModel deck;

    public CardModel() { }

    public UUID getId() {
        return id;
    }

    public String getCardName() {
        return cardName;
    }

    public String getScryfallId() {
        return scryfallId;
    }
}