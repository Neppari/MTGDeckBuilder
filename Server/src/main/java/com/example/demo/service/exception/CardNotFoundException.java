package com.example.demo.service.exception;

/**
 * Exception thrown when Scryfall cannot find the requested card.
 */
public class CardNotFoundException extends CardServiceException {

    public CardNotFoundException(String message) {
        super(message);
    }

    public CardNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}

