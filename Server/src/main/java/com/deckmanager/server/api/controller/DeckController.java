package com.deckmanager.server.api.controller;

import com.deckmanager.server.api.dto.DeckDto;
import com.deckmanager.server.api.endpoints.DeckEndpoints;
import com.deckmanager.server.api.services.DeckService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(DeckEndpoints.BASE)
public class DeckController {

    private final DeckService deckService;

    public DeckController(DeckService deckService) {
        this.deckService = deckService;
    }

    @GetMapping
    public List<DeckDto> getAll() {
        return deckService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<DeckDto> getById(@PathVariable UUID id) {
        DeckDto decks = deckService.findById(id);

        if (decks == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(decks);
    }

    @PostMapping
    public ResponseEntity<DeckDto> create(@RequestBody DeckDto deck) {
        DeckDto created = deckService.create(deck);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.getId())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @GetMapping("/random")
    public ResponseEntity<DeckDto> getRandomDeck() {
        DeckDto randomDeck = deckService.getRandomDeck();
        return ResponseEntity.ok(randomDeck);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DeckDto> update(@PathVariable UUID id, @RequestBody DeckDto deck) {
        return deckService.update(id, deck)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        deckService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
