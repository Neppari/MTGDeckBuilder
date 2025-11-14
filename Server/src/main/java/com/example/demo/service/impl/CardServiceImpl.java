package com.example.demo.service.impl;

import com.example.demo.model.Card;
import com.example.demo.service.CardService;
import com.example.demo.service.exception.CardNotFoundException;
import com.example.demo.service.exception.CardServiceException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClientResponseException;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class CardServiceImpl implements CardService {

    private static final Logger LOGGER = LoggerFactory.getLogger(CardServiceImpl.class);

    private static final String CARD_BY_NAME_URL = "https://api.scryfall.com/cards/named?exact={name}";
    private static final String CARD_BY_ID_URL = "https://api.scryfall.com/cards/{id}";

    private final RestTemplate restTemplate;

    public CardServiceImpl(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Override
    public Card getCardByExactName(String exactName) {
        return fetchCard(CARD_BY_NAME_URL, Map.of("name", exactName), "Card not found for name '%s'".formatted(exactName));
    }

    @Override
    public Card getCardById(String scryfallId) {
        return fetchCard(CARD_BY_ID_URL, Map.of("id", scryfallId), "Card not found for id '%s'".formatted(scryfallId));
    }

    private Card fetchCard(String url, Map<String, ?> uriVariables, String notFoundMessage) {
        try {
            return restTemplate.getForObject(url, Card.class, uriVariables);
        } catch (HttpClientErrorException ex) {
            if (ex.getStatusCode() == HttpStatus.NOT_FOUND) {
                throw new CardNotFoundException(notFoundMessage, ex);
            }
            LOGGER.error("Failed request to Scryfall (client error): {}", ex.getMessage(), ex);
            throw new CardServiceException("Client error while calling Scryfall", ex);
        } catch (RestClientResponseException ex) {
            LOGGER.error("Failed request to Scryfall (response error): {}", ex.getMessage(), ex);
            throw new CardServiceException("Error while calling Scryfall", ex);
        }
    }
}
