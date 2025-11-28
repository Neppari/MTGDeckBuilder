package com.deckmanager.server.api.controller;

import java.net.URI;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.deckmanager.server.api.dto.DeckDto;
import com.deckmanager.server.api.endpoints.DeckEndpoints;
import com.deckmanager.server.api.services.DeckService;

@RestController
@RequestMapping(DeckEndpoints.BASE)
public class DeckController {

    private static final Logger LOGGER = LoggerFactory.getLogger(DeckController.class);
    private final DeckService deckService;

    public DeckController(DeckService deckService) {
        this.deckService = deckService;
    }

    /*
     * Retrieves a deck by its ID.
     * @param id The ID of the deck to retrieve.
     * @return The retrieved deck.
     */
    @GetMapping("/{id}")
    public ResponseEntity<DeckDto> getById(@PathVariable UUID id) {
        LOGGER.debug("Fetching deck by ID: {}", id);
        DeckDto deck = deckService.findById(id);

        if (deck == null) {
            LOGGER.debug("Deck not found for ID: {}", id);
            return ResponseEntity.noContent().build();
        }

        LOGGER.debug("Fetched deck for ID {}: {}", id, deck);
        return ResponseEntity.ok(deck);
    }

    /*
     * Creates a new deck.
     * @param deck The deck to be created.
     * @return The created deck.
     */
    @PostMapping
    public ResponseEntity<DeckDto> create(@RequestBody DeckDto deck) {
        LOGGER.debug("Creating deck: {}", deck);
        DeckDto created = deckService.create(deck);

        URI location = ServletUriComponentsBuilder
            .fromCurrentRequest()
            .path("/{id}")
            .buildAndExpand(created.getId())
            .toUri();
            
        LOGGER.debug("Created deck: {} at location: {}", created, location);
        return ResponseEntity.created(location).body(created);
    }

    /*
     * Fetches a random deck.
     * @return The retrieved random deck.
     */
    @GetMapping("/random")
    public DeckDto getRandomDeck() {
        LOGGER.debug("Fetching random deck");
        DeckDto randomDeck = deckService.getRandomDeck();

        LOGGER.debug("Fetched random deck: {}", randomDeck);
        return randomDeck;
    }

    /*
     * Updates an existing deck.
     * @param id The ID of the deck to update.
     * @param deck The updated deck data.
     * @return The updated deck or a not found response.
     */
    @PutMapping("/{id}")
    public ResponseEntity<DeckDto> update(@PathVariable UUID id, @RequestBody DeckDto deck) {
        LOGGER.debug("Updating deck with ID: {} and data: {}", id, deck);

        return deckService.update(id, deck)
                .map(updated -> {
                    LOGGER.debug("Updated deck: {}", updated);
                    return ResponseEntity.ok(updated);
                })
                .orElseGet(() -> {
                    LOGGER.debug("Deck not found for update with ID: {}", id);
                    return ResponseEntity.notFound().build();
                });
    }

    /*
     * Deletes a deck by its ID.
     * @param id The ID of the deck to delete.
     * @return A response entity indicating the result.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        LOGGER.debug("Deleting deck with ID: {}", id);
        deckService.delete(id);

        LOGGER.debug("Deleted deck with ID: {}", id);
        return ResponseEntity.noContent().build();
    }
}
