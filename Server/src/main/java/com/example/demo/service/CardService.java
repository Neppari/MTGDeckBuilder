package com.example.demo.service;

import com.example.demo.model.Card;

/**
 * Abstraction for retrieving Magic: The Gathering card details from Scryfall.
 */
public interface CardService {

    /**
     * Retrieves a card using Scryfall's exact-name lookup.
     *
     * @param exactName the exact card name (case insensitive)
     * @return the resolved card
     */
    Card getCardByExactName(String exactName);

    /**
     * Retrieves a card by its Scryfall ID (UUID).
     *
     * @param scryfallId the unique Scryfall card id
     * @return the resolved card
     */
    Card getCardById(String scryfallId);
}
