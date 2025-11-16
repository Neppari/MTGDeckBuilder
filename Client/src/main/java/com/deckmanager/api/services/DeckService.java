package com.deckmanager.api.services;

import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class DeckService {

    private static final Logger LOGGER = LoggerFactory.getLogger(DeckService.class);
    
    private final RestTemplate restTemplate;

    public DeckService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public DeckDto createDeck(DeckDto deck) {
        // Logic to create a deck
        return deck;
    }

    public void deleteDeck(UUID deckId) {
        // Logic to delete a deck
    }

    public DeckDto getDeck(UUID deckId) {
        // Logic to retrieve a deck
        return new DeckDto();
    }

    public DeckDto updateDeck(DeckDto deck) {
        // Logic to update a deck
        return deck;
    }

}
