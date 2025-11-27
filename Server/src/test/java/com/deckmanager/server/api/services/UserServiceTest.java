package com.deckmanager.server.api.services;

import com.deckmanager.server.api.dto.DeckDto;
import com.deckmanager.server.database.models.UserModel;
import com.deckmanager.server.database.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    UserRepository repo;
    @InjectMocks
    UserService service;

    // user with decks
    @Test
    void userHasDecks_ok() {
        UUID id = UUID.randomUUID();
        UserModel user = mock(UserModel.class);
        when(user.getDecks()).thenReturn(List.of(new DeckDto(), new DeckDto()));
        when(repo.findById(id)).thenReturn(Optional.of(user));

        List<DeckDto> out = service.getUserDecks(id);

        assertEquals(2, out.size());
    }

    // missing user
    @Test
    void noUser_throwsError() {
        UUID id = UUID.randomUUID();
        when(repo.findById(id)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> service.getUserDecks(id));
    }

    // user with no decks
    @Test
    void userNoDecks_emptyList() {
        UUID id = UUID.randomUUID();
        UserModel user = mock(UserModel.class);
        when(user.getDecks()).thenReturn(List.of());
        when(repo.findById(id)).thenReturn(Optional.of(user));

        List<DeckDto> out = service.getUserDecks(id);

        assertTrue(out.isEmpty());
    }
}


