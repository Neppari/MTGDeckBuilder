package com.deckmanager.server.api.services;

import com.deckmanager.server.api.dto.CardDto;
import com.deckmanager.server.api.dto.CardImageUris;
import com.deckmanager.server.api.dto.CardPrices;
import com.deckmanager.server.api.endpoints.ScryfallEndpoints;
import com.deckmanager.server.api.services.exception.CardServiceException;
import com.deckmanager.server.database.models.CardModel;
import com.deckmanager.server.database.repository.CardRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.nio.charset.StandardCharsets;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyMap;
import static org.mockito.Mockito.eq;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CardServiceTest {

    @Mock
    RestTemplate restTemplate;
    @Mock
    CardRepository cardRepository;
    @Mock
    MtgjsonPriceService mtgjsonPriceService;
    @Mock
    JustTcgPriceService justTcgPriceService;
    @InjectMocks
    CardService cardService;

    private static CardDto card(String id, String name) {
        return new CardDto(
                id,
                name,
                "{R}",
                "Instant",
                "Text",
                "Set",
                "common",
                "u",
                new CardPrices("1", null, null, "1", null, "1"),
                new CardImageUris("s", "n", "l", "p", "a", "b")
        );
    }

    private static HttpClientErrorException http(HttpStatus status) {
        return HttpClientErrorException.create(
                status,
                status.getReasonPhrase(),
                HttpHeaders.EMPTY,
                new byte[0],
                StandardCharsets.UTF_8
        );
    }

    // card found in DB
    @Test
    void getCardByExactName_ShouldReturnCard_WhenFoundInDatabase() {
        CardDto expected = card("id1", "Name");
        CardModel model = new CardModel(expected);
        when(cardRepository.findByName("Name")).thenReturn(model);

        CardDto actual = cardService.getCardByExactName("Name");

        assertThat(actual)
                .usingRecursiveComparison()
                .isEqualTo(expected);
    }

    // invalid input / Scryfall 404 -> NOT_FOUND
    @Test
    void getCardByExactName_ShouldThrowNotFound_WhenScryfallReturns404() {
        when(cardRepository.findByName("X")).thenReturn(null);
        when(restTemplate.getForObject(eq(ScryfallEndpoints.CARD_BY_NAME_URL),
                eq(CardDto.class),
                anyMap()))
                .thenThrow(http(HttpStatus.NOT_FOUND));

        CardServiceException ex =
                assertThrows(CardServiceException.class, () -> cardService.getCardByExactName("X"));

        assertEquals(HttpStatus.NOT_FOUND, ex.getStatus());
    }

    // remote returns null card
    @Test
    void getCardByExactName_ShouldReturnNull_WhenRemoteReturnsNull() {
        when(cardRepository.findByName("Y")).thenReturn(null);
        when(restTemplate.getForObject(eq(ScryfallEndpoints.CARD_BY_NAME_URL),
                eq(CardDto.class),
                anyMap()))
                .thenReturn(null);

        CardDto out = cardService.getCardByExactName("Y");

        assertNull(out);
    }

    // BAD_GATEWAY branch
    @Test
    void getCardByExactName_ShouldThrowBadGateway_WhenScryfallClientError() {
        when(cardRepository.findByName("Z")).thenReturn(null);
        when(restTemplate.getForObject(eq(ScryfallEndpoints.CARD_BY_NAME_URL),
                eq(CardDto.class),
                anyMap()))
                .thenThrow(http(HttpStatus.BAD_REQUEST));

        CardServiceException ex =
                assertThrows(CardServiceException.class, () -> cardService.getCardByExactName("Z"));

        assertEquals(HttpStatus.BAD_GATEWAY, ex.getStatus());
    }

}


