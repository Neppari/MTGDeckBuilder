package com.deckmanager.api.controller;

import com.deckmanager.api.dto.Deck;
import com.deckmanager.api.endpoints.DeckEndpoints;
import com.deckmanager.api.services.DeckService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping(DeckEndpoints.BASE)
public class DeckController {

    private final DeckService deckService;

    public DeckController(DeckService deckService) {
        this.deckService = deckService;
    }

    @GetMapping
    public List<Deck> getAll() {
        return deckService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Deck> getById(@PathVariable Long id) {
        return deckService.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Deck> create(@RequestBody Deck deck) {
        Deck created = deckService.create(deck);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.getId())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Deck> update(@PathVariable Long id, @RequestBody Deck deck) {
        return deckService.update(id, deck)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        boolean removed = deckService.delete(id);
        return removed ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
