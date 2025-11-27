package com.deckmanager.server.api.controller;

import com.deckmanager.server.api.dto.CardDto;
import com.deckmanager.server.api.endpoints.CardEndpoints;
import com.deckmanager.server.api.services.CardService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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

    private static final Logger LOGGER = LoggerFactory.getLogger(CardController.class);
    private final CardService cardService;

    public CardController(CardService cardService) {
        this.cardService = cardService;
    }

    /**
     * Fetches card data and price information using Scryfall's exact-name lookup.
     * @param exactName The exact name of the card to look up.
     * @return The retrieved card.
     */
    @GetMapping("/named")
    public ResponseEntity<CardDto> getByExactName(@RequestParam("exact") String exactName) {
        LOGGER.debug("Fetching card by exact name: {}", exactName);
        CardDto card = cardService.getCardByExactName(exactName);

        LOGGER.debug("Fetched card for name '{}': {}", exactName, card);
        return ResponseEntity.ok(card);
    }

    /**
     * Fetches card data by its Scryfall ID.
     * @param scryfallId The Scryfall ID of the card.
     * @return The retrieved card.
     */
    @GetMapping(CardEndpoints.WITH_SCRYFALL_ID)
    public ResponseEntity<CardDto> getById(@PathVariable String scryfallId) {
        LOGGER.debug("Fetching card by Scryfall ID: {}", scryfallId);
        CardDto card = cardService.getCardById(scryfallId);

        LOGGER.debug("Fetched card for Scryfall ID '{}': {}", scryfallId, card);
        return ResponseEntity.ok(card);
    }

    /**
     * Fetches a random card from Scryfall.
     * @return The retrieved random card.
     */
    @GetMapping(CardEndpoints.RANDOM)
    public ResponseEntity<CardDto> getRandomCard() {
        LOGGER.debug("Fetching random card");
        CardDto card = cardService.getRandomCard();

        LOGGER.debug("Fetched random card: {}", card);
        return ResponseEntity.ok(card);
    }
}
