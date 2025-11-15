package com.example.demo.controller;

import com.example.demo.model.Card;
import com.example.demo.service.CardService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/cards")
public class CardController {

    private final CardService cardService;

    public CardController(CardService cardService) {
        this.cardService = cardService;
    }

    /**
     * Fetches card data and price information using Scryfall's exact-name lookup.
     */
    @GetMapping("/named")
    public ResponseEntity<Card> getByExactName(@RequestParam("exact") String exactName) {
        Card card = cardService.getCardByExactName(exactName);
        return ResponseEntity.ok(card);
    }

    /**
     * Fetches card data by its Scryfall ID (UUID).
     */
    @GetMapping("/{scryfallId}")
    public ResponseEntity<Card> getById(@PathVariable String scryfallId) {
        Card card = cardService.getCardById(scryfallId);
        return ResponseEntity.ok(card);
    }
}
