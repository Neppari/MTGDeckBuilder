package com.deckmanager.server.api.controller;

import com.deckmanager.server.api.dto.CardDto;
import com.deckmanager.server.api.endpoints.CardEndpoints;
import com.deckmanager.server.api.services.CardService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(CardEndpoints.BASE)
public class CardController {

    private final CardService cardService;

    public CardController(CardService cardService) {
        this.cardService = cardService;
    }

    /**
     * Fetches card data and price information using Scryfall's exact-name lookup.
     */
    @GetMapping("/named")
    public ResponseEntity<CardDto> getByExactName(@RequestParam("exact") String exactName) {
        CardDto card = cardService.getCardByExactName(exactName);
        return ResponseEntity.ok(card);
    }

    /**
     * Fetches card data by its Scryfall ID (UUID).
     */
    @GetMapping("/{scryfallId}")
    public ResponseEntity<CardDto> getById(@PathVariable String scryfallId) {
        CardDto card = cardService.getCardById(scryfallId);
        return ResponseEntity.ok(card);
    }

    /**
     * Fetches a random card from Scryfall.
     */
    @GetMapping("/random")
    public ResponseEntity<CardDto> getRandomCard() {
        CardDto card = cardService.getRandomCard();
        return ResponseEntity.ok(card);
    }

    @DeleteMapping("/{scryfallId}")
    public ResponseEntity<Object> deleteById(@PathVariable String scryfallId) {
        cardService.deleteCardById(scryfallId);
        return ResponseEntity.noContent().build();
    }
}
