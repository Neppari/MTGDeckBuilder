package com.deckmanager.client.api.services;

import com.deckmanager.client.api.endpoints.Routes;
import com.deckmanager.client.dto.DeckDto;
import com.deckmanager.client.dto.UserDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.util.Collections;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    RestTemplate restTemplate;
    @InjectMocks
    UserService service;

    @BeforeEach
    void init() {
        new Routes().setServerUri("http://x");
    }

    @Test
    void getDecks_ok() {
        UUID id = UUID.randomUUID();
        DeckDto[] body = { new DeckDto(), new DeckDto() };
        String url = "http://x/api/users/" + id + "/decks";
        when(restTemplate.getForEntity(url, DeckDto[].class))
                .thenReturn(ResponseEntity.ok(body));

        DeckDto[] out = service.getUserDecks(id);

        assertNotNull(out);
        assertEquals(2, out.length);
    }

    @Test
    void getDecks_errorNull() {
        UUID id = UUID.randomUUID();
        String url = "http://x/api/users/" + id + "/decks";
        when(restTemplate.getForEntity(url, DeckDto[].class))
                .thenReturn(ResponseEntity.status(HttpStatus.BAD_REQUEST).build());

        assertNull(service.getUserDecks(id));
    }
}


