package com.deckmanager.client.api.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.deckmanager.client.dto.CardDto;
import com.deckmanager.client.api.endpoints.CardEndpoints;

@Service
public class CardService {

    private static final Logger LOGGER = LoggerFactory.getLogger(CardService.class);
    private final RestTemplate restTemplate;

    public CardService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    /*
     * Retrieves a card by its Scryfall ID.
     * @param scryfallId The Scryfall ID of the card to retrieve.
     * @return The retrieved card.
     */
    public CardDto getCardById(String scryfallId) {
        LOGGER.debug("Retrieving card with Scryfall ID: {}", scryfallId);

        ResponseEntity<CardDto> response = restTemplate.getForEntity(
            CardEndpoints.getServerBase() + CardEndpoints.withId(scryfallId),
            CardDto.class);

        CardDto card = response.getBody();
        LOGGER.debug("Retrieved card for Scryfall ID {}: {}", scryfallId, card);

        return card;
    }

    /*
     * Retrieves a random card.
     * @return The retrieved random card.
     */
    public CardDto getRandomCard() {
        LOGGER.debug("Retrieving random card.");

        ResponseEntity<CardDto> response = restTemplate.getForEntity(
            CardEndpoints.getServerBase() + CardEndpoints.RANDOM,
            CardDto.class);

        CardDto card = response.getBody();
        LOGGER.debug("Retrieved random card: {}", card);

        return card;
    }

    /*
     * Retrieves a card by its exact name using Scryfall's exact-name lookup.
     * @param exactName The exact name of the card to retrieve.
     * @return The retrieved card.
     */
    public CardDto getCardByExactName(String exactName) {
        LOGGER.debug("Retrieving card with Scryfall ID: {}", exactName);

        ResponseEntity<CardDto> response = restTemplate.getForEntity(
            CardEndpoints.getServerBase() + CardEndpoints.named(exactName),
            CardDto.class);

        CardDto card = response.getBody();
        LOGGER.debug("Retrieved card for Scryfall ID {}: {}", exactName, card);

        return card;
    }
}
