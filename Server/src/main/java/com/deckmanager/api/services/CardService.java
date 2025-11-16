package com.deckmanager.api.services;

import com.deckmanager.api.dto.Card;
import com.deckmanager.api.endpoints.ScryfallEndpoints;
import com.deckmanager.api.services.exception.CardServiceException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClientResponseException;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class CardService {

    private static final Logger LOGGER = LoggerFactory.getLogger(CardService.class);

    private final RestTemplate restTemplate;

    public CardService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public Card getCardByExactName(String exactName) {
        return fetchCard(ScryfallEndpoints.CARD_BY_NAME_URL, Map.of("name", exactName),
                "Card not found for name '%s'".formatted(exactName));
    }

    public Card getCardById(String scryfallId) {
        return fetchCard(ScryfallEndpoints.CARD_BY_ID_URL, Map.of("id", scryfallId),
                "Card not found for id '%s'".formatted(scryfallId));
    }

    private Card fetchCard(String url, Map<String, ?> uriVariables, String notFoundMessage) {
        try {
            return restTemplate.getForObject(url, Card.class, uriVariables);
        } catch (HttpClientErrorException ex) {
            if (ex.getStatusCode() == HttpStatus.NOT_FOUND) {
                throw new CardServiceException(notFoundMessage, HttpStatus.NOT_FOUND, ex);
            }
            LOGGER.error("Failed request to Scryfall (client error): {}", ex.getMessage(), ex);
            throw new CardServiceException("Client error while calling Scryfall",
                    HttpStatus.BAD_GATEWAY, ex);
        } catch (RestClientResponseException ex) {
            LOGGER.error("Failed request to Scryfall (response error): {}", ex.getMessage(), ex);
            throw new CardServiceException("Error while calling Scryfall",
                    HttpStatus.BAD_GATEWAY, ex);
        }
    }
}


