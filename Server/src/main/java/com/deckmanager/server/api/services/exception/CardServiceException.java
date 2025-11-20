package com.deckmanager.server.api.services.exception;

import org.springframework.http.HttpStatus;

/**
 * Exception for Scryfall integration errors.
 *
 * Encodes an HTTP status so the API layer can map errors consistently
 * without needing multiple exception subclasses.
 */
public class CardServiceException extends RuntimeException {

    private final HttpStatus status;

    public CardServiceException(String message, HttpStatus status) {
        super(message);
        this.status = status;
    }

    public CardServiceException(String message, HttpStatus status, Throwable cause) {
        super(message, cause);
        this.status = status;
    }

    public HttpStatus getStatus() {
        return status;
    }
}
