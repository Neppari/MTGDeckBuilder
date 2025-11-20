package com.deckmanager.client.api.services;

import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.deckmanager.client.api.endpoints.DeckEndpoints;
import com.deckmanager.client.dto.DeckDto;

@Service
public class DeckService {

    private static final Logger LOGGER = LoggerFactory.getLogger(DeckService.class);
    
    private final RestTemplate restTemplate;

    public DeckService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    /*
     * Creates a new deck.
     * @param deck The deck to be created.
     * @return The created deck.
     */
    public DeckDto createDeck(DeckDto deck) {
        ResponseEntity<DeckDto> response = restTemplate.postForEntity(
            DeckEndpoints.getServerBase(),
            deck,
            DeckDto.class
        );
        return response.getBody();
    }

    /*
     * Deletes a deck.
     * @param deckId The ID of the deck to be deleted.
     * @return true if deletion was successful, false otherwise.
     */
    public boolean deleteDeck(UUID deckId) {
        String url = DeckEndpoints.getServerBase() + DeckEndpoints.withId(deckId.toString());
        ResponseEntity<Void> response = restTemplate.exchange(
            url,
            HttpMethod.DELETE,
            null,
            Void.class
        );
        return response.getStatusCode().is2xxSuccessful();
    }

    /*
     * Retrieves a deck by its ID.
     * @param deckId The ID of the deck to retrieve.
     * @return The retrieved deck.
     */
    public DeckDto getDeck(UUID deckId) {
        String url = DeckEndpoints.getServerBase() + DeckEndpoints.withId(deckId.toString());
        ResponseEntity<DeckDto> response = restTemplate.getForEntity(
            url,
            DeckDto.class
        );
        return response.getBody();
    }

    /*
     * Updates an existing deck.
     * @param deck The deck to update.
     * @return The updated deck.
     */
    public DeckDto updateDeck(DeckDto deck) {
        // Implement update logic as needed
        return deck;
    }
}
