package com.deckmanager.client.api.services;

import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.HttpMethod;

import com.deckmanager.client.api.endpoints.CardEndpoints;
import com.deckmanager.client.api.endpoints.UserEndpoints;
import com.deckmanager.client.dto.CardDto;

@Service
public class CardService {

    private static final Logger LOGGER = LoggerFactory.getLogger(CardService.class);

    private final RestTemplate restTemplate;

    public CardService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    /*
     * Creates a new card.
     * @param card The card to be created.
     * @return The created card.
     */
    public CardDto createCard(CardDto card) {

        ResponseEntity<CardDto> response = restTemplate.postForEntity(
            UserEndpoints.getServerBase(),
            card,
            CardDto.class);

        return response.getBody();
    }

    /*
     * Deletes a card.
     * @param cardId The ID of the card to be deleted.
     * @return true if deletion was successful, false otherwise.
     */
    public boolean deleteCard(UUID cardId) {
        String url = CardEndpoints.getServerBase() + CardEndpoints.withId(cardId.toString());
        ResponseEntity<Void> response = restTemplate.exchange(
            url,
            HttpMethod.DELETE,
            null,
            Void.class
        );
        return response.getStatusCode().is2xxSuccessful();
    }

    /*
     * Retrieves a card by its ID.
     * @param cardId The ID of the card to retrieve.
     * @return The retrieved card.
     */
    public CardDto getCard(UUID cardId) {
        ResponseEntity<CardDto> response = restTemplate.getForEntity(
            CardEndpoints.getServerBase() + CardEndpoints.withId(cardId.toString()),
            CardDto.class);

        return response.getBody();
    }

    /*
     * Retrieves a card by its Scryfall ID.
     * @param scryfallId The Scryfall ID of the card to retrieve.
     * @return The retrieved card.
     */
    public CardDto getCard(String scryfallId) {
        ResponseEntity<CardDto> response = restTemplate.getForEntity(
            CardEndpoints.getServerBase() + CardEndpoints.withId(scryfallId),
            CardDto.class);

        return response.getBody();
    }

    /*
     * Updates an existing card.
     * @param card The card to update.
     * @return The updated card.
     */
    public CardDto updateCard(CardDto card) {
        ResponseEntity<CardDto> response = restTemplate.exchange(
            CardEndpoints.getServerBase(),
            HttpMethod.PUT,
            null,
            CardDto.class
        );

        return response.getBody();
    }
}
