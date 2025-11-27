package com.deckmanager.client.api.controller;

import com.deckmanager.client.dto.DeckDto;
import com.deckmanager.client.api.endpoints.DeckEndpoints;
import com.deckmanager.client.api.services.DeckService;

import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(DeckEndpoints.BASE)
public class DeckController {

    private static final Logger LOGGER = LoggerFactory.getLogger(DeckController.class);
    private final DeckService deckService;

    public DeckController(DeckService deckService) {
        this.deckService = deckService;
    }

    /*
     * Creates a new deck.
     * @param deck The deck to be created.
     * @return The created deck.
     */
    @PostMapping
    public ResponseEntity<DeckDto> createDeck(@RequestBody DeckDto deck) {
        LOGGER.debug("Creating deck: {}", deck);
        DeckDto createdDeck = deckService.createDeck(deck);

        LOGGER.debug("Created deck: {}", createdDeck);
        return new ResponseEntity<>(createdDeck, HttpStatus.CREATED);
    }

    /*
     * Deletes a deck.
     * @param deckId The ID of the deck to be deleted.
     */
    @DeleteMapping(DeckEndpoints.WITH_ID)
    public ResponseEntity<String> deleteDeck(@PathVariable UUID deckId) {
        LOGGER.debug("Deleting deck with ID: {}", deckId);
        deckService.deleteDeck(deckId);

        LOGGER.debug("Deleted deck with ID: {}", deckId);
        return new ResponseEntity<>("Sucessfully deleted deck.", HttpStatus.NO_CONTENT);
    }

    /*
     * Retrieves a deck with the given ID.
     * @param deckId The ID of the deck to retrieve.
     * @return The retrieved deck.
     */
    @GetMapping(DeckEndpoints.WITH_ID)
    public ResponseEntity<DeckDto> getDeck(@PathVariable UUID deckId) {
        LOGGER.debug("Fetching deck with ID: {}", deckId);
        DeckDto deck = deckService.getDeck(deckId);
        
        if (deck == null) {
            LOGGER.debug("Deck not found for ID: {}", deckId);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }

        LOGGER.debug("Fetched deck for ID {}: {}", deckId, deck);
        return new ResponseEntity<>(deck, HttpStatus.OK);
    }

    /*
     * Retrieves a random deck.
     * @return A randomly generated deck.
     */
    @GetMapping("/random")
    public ResponseEntity<DeckDto> getRandomDeck() {
        LOGGER.debug("Fetching random deck");
        DeckDto randomDeck = deckService.getRandomDeck();

        LOGGER.debug("Fetched random deck: {}", randomDeck);
        return new ResponseEntity<>(randomDeck, HttpStatus.OK);
    }

    /*
     * Updates an existing deck.
     * @param deck The deck with updated information.
     * @return The updated deck.
     */
    @PutMapping
    public ResponseEntity<DeckDto> updateDeck(@RequestBody DeckDto deck) {
        LOGGER.debug("Updating deck: {}", deck);
        DeckDto updatedDeck = deckService.updateDeck(deck);

        LOGGER.debug("Updated deck: {}", updatedDeck);
        return new ResponseEntity<>(updatedDeck, HttpStatus.OK);
    }
}