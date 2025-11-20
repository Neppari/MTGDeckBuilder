package com.deckmanager.server.api.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.deckmanager.server.api.services.exception.CardServiceException;

import java.time.Instant;

// TODO: Using this causes swagger to not work. Uncomment if needed and just don't use swagger.

/* @ControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(CardServiceException.class)
    public ResponseEntity<ApiError> handleCardServiceException(CardServiceException ex, HttpServletRequest request) {
        HttpStatus status = ex.getStatus() != null ? ex.getStatus() : HttpStatus.BAD_GATEWAY;
        return buildResponse(status, ex.getMessage(), request.getRequestURI());
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiError> handleIllegalArgument(IllegalArgumentException ex, HttpServletRequest request) {
        return buildResponse(HttpStatus.BAD_REQUEST, ex.getMessage(), request.getRequestURI());
    }

    private ResponseEntity<ApiError> buildResponse(HttpStatus status, String message, String path) {
        ApiError error = new ApiError(Instant.now(), status.value(), status.getReasonPhrase(), message, path);
        return ResponseEntity.status(status).body(error);
    }

    /**
     * Simple API error representation to standardize responses.
     *
    public record ApiError(Instant timestamp, int status, String error, String message, String path) { }
}
*/