package com.deckmanager.server.database.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import com.deckmanager.server.database.models.CardModel;

/*
 * Provides database access for CardModel entities.
 */
public interface CardRepository extends JpaRepository<CardModel, UUID> {
    
    /*
     * Finds a card by its Scryfall ID.
     * @param scryfallId The Scryfall ID of the card.
     * @return The found card, or null if not found.
     */
    CardModel findByScryfallId(String scryfallId);

    /*
     * Finds a card by its exact Scryfall name.
     * @param exactName The exact name of the card.
     * @return The found card, or null if not found.
     */
    CardModel findByName(String exactName);
}