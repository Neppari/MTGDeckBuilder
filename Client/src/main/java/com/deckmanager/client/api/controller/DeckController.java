package com.deckmanager.client.api.controller;

import com.deckmanager.client.dto.DeckDto;
import com.deckmanager.client.api.endpoints.DeckEndpoints;
import com.deckmanager.client.api.services.DeckService;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(DeckEndpoints.BASE)
public class DeckController {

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
        DeckDto createdDeck = deckService.createDeck(deck);
        return new ResponseEntity<>(createdDeck, HttpStatus.CREATED);
    }

    /*
     * Deletes a deck.
     * @param deckId The ID of the deck to be deleted.
     */
    @DeleteMapping(DeckEndpoints.WITH_ID)
    public ResponseEntity<String> deleteDeck(@PathVariable UUID deckId) {
        deckService.deleteDeck(deckId);
        return new ResponseEntity<>("Sucessfully deleted deck.", HttpStatus.NO_CONTENT);
    }

    /*
     * Retrieves a deck with the given ID.
     * @param deckId The ID of the deck to retrieve.
     * @return The retrieved deck.
     */
    @GetMapping(DeckEndpoints.WITH_ID)
    public ResponseEntity<DeckDto> getDeck(@PathVariable UUID deckId) {
        DeckDto deck = deckService.getDeck(deckId);

        if (deck == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(deck, HttpStatus.OK);
    }

    /*
     * Updates an existing deck.
     * @param deck The deck with updated information.
     * @return The updated deck.
     */
    @PutMapping
    public ResponseEntity<DeckDto> updateDeck(@RequestBody DeckDto deck) {
        DeckDto updatedDeck = deckService.updateDeck(deck);
        return new ResponseEntity<>(updatedDeck, HttpStatus.OK);
    }
}