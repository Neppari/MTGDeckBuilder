package com.deckmanager.api.controller;

import com.deckmanager.api.endpoints.CardEndpoints;
import com.deckmanager.api.dto.CardDto;
import com.deckmanager.api.services.CardService;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(CardEndpoints.BASE)
public class CardController {

    private final CardService cardService;

    public CardController(CardService cardService) {
        this.cardService = cardService;
    }

    @PostMapping(CardEndpoints.CREATE)
    public ResponseEntity<CardDto> createCard(@RequestBody CardDto card) {
        CardDto createdCard = cardService.createCard(card);
        return new ResponseEntity<>(createdCard, HttpStatus.CREATED);
    }

    @DeleteMapping(CardEndpoints.DELETE)
    public ResponseEntity<String> deleteCard(@PathVariable UUID cardId) {
        cardService.deleteCard(cardId);
        return new ResponseEntity<String>("Successfully deleted card.", HttpStatus.NO_CONTENT);
    }

    @GetMapping(CardEndpoints.GET)
    public ResponseEntity<CardDto> getCard(@PathVariable UUID cardId) {
        CardDto card = cardService.getCard(cardId);

        if (card == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(card, HttpStatus.OK);
    }

    @PutMapping(CardEndpoints.UPDATE)
    public ResponseEntity<CardDto> updateCard(@RequestBody CardDto card) {
        CardDto updatedCard = cardService.updateCard(card);
        return new ResponseEntity<>(updatedCard, HttpStatus.OK);
    }
}