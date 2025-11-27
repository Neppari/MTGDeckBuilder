package com.deckmanager.client.api.services;

import com.deckmanager.client.api.endpoints.Routes;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isNull;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DeckServiceTest {

    @Mock
    RestTemplate restTemplate;
    @InjectMocks
    DeckService service;

    @BeforeEach
    void init() {
        new Routes().setServerUri("http://x");
    }

    @Test
    void deleteOk_returnsTrue() {
        UUID id = UUID.randomUUID();
        String url = "http://x/api/decks/" + id;
        when(restTemplate.exchange(eq(url), eq(HttpMethod.DELETE), isNull(), eq(Void.class)))
                .thenReturn(ResponseEntity.noContent().build());

        assertTrue(service.deleteDeck(id));
    }

    // invalid: server error
    @Test
    void deleteError_returnsFalse() {
        UUID id = UUID.randomUUID();
        String url = "http://x/api/decks/" + id;
        when(restTemplate.exchange(eq(url), eq(HttpMethod.DELETE), isNull(), eq(Void.class)))
                .thenReturn(ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build());

        assertFalse(service.deleteDeck(id));
    }
}


