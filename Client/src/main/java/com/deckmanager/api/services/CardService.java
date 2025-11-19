package com.deckmanager.api.services;

import com.deckmanager.api.dto.CardDto;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class CardService {

    private static final Logger LOGGER = LoggerFactory.getLogger(CardService.class);

    private final RestTemplate restTemplate;

    public CardService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public CardDto createCard(CardDto card) {
        // Logic to create a card
        return card;
    }

    public void deleteCard(UUID cardId) {
        // Logic to delete a card
    }

    public CardDto getCard(UUID cardId) {
        // Logic to retrieve a card
        return new CardDto();
    }

    public CardDto updateCard(CardDto card) {
        // Logic to update a card
        return card;
    }
}
