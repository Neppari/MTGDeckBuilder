package com.example.demo.service.exception;

/**
 * Base exception for Scryfall integration errors.
 */
public class CardServiceException extends RuntimeException {

    public CardServiceException(String message) {
        super(message);
    }

    public CardServiceException(String message, Throwable cause) {
        super(message, cause);
    }
}

