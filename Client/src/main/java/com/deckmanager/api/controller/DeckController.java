package com.deckmanager.api.controller;

import com.deckmanager.api.endpoints.DeckEndpoints;
import com.deckmanager.api.services.DeckDto;
import com.deckmanager.api.services.DeckService;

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

    @PostMapping(DeckEndpoints.CREATE)
    public ResponseEntity<DeckDto> createDeck(@RequestBody DeckDto deck) {
        DeckDto createdDeck = deckService.createDeck(deck);
        return new ResponseEntity<>(createdDeck, HttpStatus.CREATED);
    }

    @DeleteMapping(DeckEndpoints.DELETE)
    public ResponseEntity<String> deleteDeck(@PathVariable UUID deckId) {
        deckService.deleteDeck(deckId);
        return new ResponseEntity<>("Sucessfully deleted deck.", HttpStatus.NO_CONTENT);
    }

    @GetMapping(DeckEndpoints.GET)
    public ResponseEntity<DeckDto> getDeck(@PathVariable UUID deckId) {
        DeckDto deck = deckService.getDeck(deckId);

        if (deck == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(deck, HttpStatus.OK);
    }

    @PutMapping(DeckEndpoints.UPDATE)
    public ResponseEntity<DeckDto> updateDeck(@RequestBody DeckDto deck) {
        DeckDto updatedDeck = deckService.updateDeck(deck);
        return new ResponseEntity<>(updatedDeck, HttpStatus.OK);
    }
}