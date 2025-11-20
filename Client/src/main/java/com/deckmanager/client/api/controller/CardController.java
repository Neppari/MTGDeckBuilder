package com.deckmanager.client.api.controller;

import com.deckmanager.client.api.endpoints.CardEndpoints;
import com.deckmanager.client.api.endpoints.DeckEndpoints;
import com.deckmanager.client.api.services.CardService;
import com.deckmanager.client.dto.CardDto;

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

    /*
     * Creates a new card.
     * @param card The card to be created.
     * @return The created card.
     */
    @PostMapping
    public ResponseEntity<CardDto> createCard(@RequestBody CardDto card) {
        CardDto createdCard = cardService.createCard(card);
        return new ResponseEntity<>(createdCard, HttpStatus.CREATED);
    }

    /*
     * Deletes a card.
     * @param cardId The ID of the card to be deleted.
     */
    @DeleteMapping(DeckEndpoints.WITH_ID)
    public ResponseEntity<String> deleteCard(@PathVariable UUID cardId) {
        cardService.deleteCard(cardId);
        return new ResponseEntity<String>("Successfully deleted card.", HttpStatus.NO_CONTENT);
    }

    /*
     * Retrieves a card with the given ID.
     * @param cardId The ID of the card to retrieve.
     * @return The retrieved card.
     */
    @GetMapping(CardEndpoints.WITH_ID)
    public ResponseEntity<CardDto> getCard(@PathVariable UUID cardId) {
        CardDto card = cardService.getCard(cardId);

        if (card == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(card, HttpStatus.OK);
    }

    /*
     * Updates an existing card.
     * @param card The card with updated information.
     * @return The updated card.
     */
    @PutMapping
    public ResponseEntity<CardDto> updateCard(@RequestBody CardDto card) {
        CardDto updatedCard = cardService.updateCard(card);
        return new ResponseEntity<>(updatedCard, HttpStatus.OK);
    }
}