package com.deckmanager.client.api.services;

import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.client.SimpleClientHttpRequestFactory;

import com.deckmanager.client.dto.DeckDto;
import com.deckmanager.client.api.endpoints.DeckEndpoints;

@Service
public class DeckService {

    private static final Logger LOGGER = LoggerFactory.getLogger(DeckService.class);
    private final RestTemplate restTemplate;

    private static final int TIMEOUT_MILLISECONDS = 30000;

    public DeckService(RestTemplate restTemplate) {
        // Configure timeouts for long-running requests
        SimpleClientHttpRequestFactory requestFactory = new SimpleClientHttpRequestFactory();
        requestFactory.setConnectTimeout(TIMEOUT_MILLISECONDS);
        requestFactory.setReadTimeout(TIMEOUT_MILLISECONDS);
        restTemplate.setRequestFactory(requestFactory);
        this.restTemplate = restTemplate;
    }

    /*
     * Creates a new deck.
     * @param deck The deck to be created.
     * @return The created deck.
     */
    public DeckDto createDeck(DeckDto deck) {
        LOGGER.debug("Creating deck: {}", deck);

        ResponseEntity<DeckDto> response = restTemplate.postForEntity(
            DeckEndpoints.getServerBase(),
            deck,
            DeckDto.class
        );
        
        DeckDto createdDeck = response.getBody();
        LOGGER.debug("Created deck result: {}", createdDeck);

        return createdDeck;
    }

    /*
     * Deletes a deck.
     * @param deckId The ID of the deck to be deleted.
     * @return true if deletion was successful, false otherwise.
     */
    public boolean deleteDeck(UUID deckId) {
        LOGGER.debug("Deleting deck with ID: {}", deckId);
        String url = DeckEndpoints.getServerBase() + DeckEndpoints.withId(deckId.toString());
        ResponseEntity<Void> response = restTemplate.exchange(
            url,
            HttpMethod.DELETE,
            null,
            Void.class
        );

        boolean success = response.getStatusCode().is2xxSuccessful();
        LOGGER.debug("Delete deck result for ID {}: {}", deckId, success);

        return success;
    }

    /*
     * Retrieves a deck by its ID.
     * @param deckId The ID of the deck to retrieve.
     * @return The retrieved deck.
     */
    public DeckDto getDeck(UUID deckId) {
        LOGGER.debug("Retrieving deck with ID: {}", deckId);
        String url = DeckEndpoints.getServerBase() + DeckEndpoints.withId(deckId.toString());
        ResponseEntity<DeckDto> response = restTemplate.getForEntity(
            url,
            DeckDto.class
        );

        DeckDto deck = response.getBody();
        LOGGER.debug("Retrieved deck for ID {}: {}", deckId, deck);
        
        return deck;
    }

    /*
     * Updates an existing deck.
     * @param deck The deck to update.
     * @return The updated deck.
     */
    public DeckDto updateDeck(@NonNull DeckDto deck) {
        LOGGER.debug("Updating deck: {}", deck);

        HttpEntity<DeckDto> requestEntity = new HttpEntity<>(deck);
        ResponseEntity<DeckDto> response = restTemplate.exchange(
            DeckEndpoints.getServerBase(),
            HttpMethod.PUT,
            requestEntity,
            DeckDto.class
        );

        DeckDto updatedDeck = response.getBody();
        LOGGER.debug("Updated deck result: {}", updatedDeck);

        return updatedDeck;
    }

    /*
     * Retrieves a random deck from the Server.
     * @return A randomly generated deck.
     */
    public DeckDto getRandomDeck() {
        LOGGER.debug("Requesting random deck from server");
        String url = DeckEndpoints.getServerBase() + DeckEndpoints.random();
        ResponseEntity<DeckDto> response = restTemplate.getForEntity(url, DeckDto.class);

        DeckDto deck = response.getBody();
        LOGGER.debug("Received random deck: {}", deck);
        return deck;
    }
}
