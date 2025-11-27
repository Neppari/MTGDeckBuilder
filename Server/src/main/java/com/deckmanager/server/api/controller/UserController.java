package com.deckmanager.server.api.controller;

import com.deckmanager.server.api.controller.payloads.CreateUserPayload;
import com.deckmanager.server.api.dto.DeckDto;
import com.deckmanager.server.api.dto.UserDto;
import com.deckmanager.server.api.services.UserService;
import com.deckmanager.server.api.endpoints.UserEndpoints;

import java.util.List;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(UserEndpoints.BASE)
public class UserController {

    private static final Logger LOGGER = LoggerFactory.getLogger(UserController.class);
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    /*
     * Creates a new user.
     * @param payload The user payload containing user information.
     * @return The created user.
     */
    @PostMapping
    public UserDto createUser(@RequestBody CreateUserPayload payload) {
        LOGGER.debug("Creating user with payload: {}", payload);
        return userService.createOrFindUser(payload);
    }

    /*
     * Deletes a user by its ID.
     * @param userId The ID of the user to be deleted.
     */
    @DeleteMapping(UserEndpoints.WITH_ID)
    public ResponseEntity<String> deleteUser(@PathVariable UUID userId) {
        LOGGER.debug("Deleting user with ID: {}", userId);

        userService.deleteUser(userId);
        LOGGER.debug("Deleted user with ID: {}", userId);
        
        return ResponseEntity.status(204).body("User deleted successfully.");
    }

    /*
     * Retrieves a user by its ID.
     * @param userId The ID of the user to retrieve.
     * @return The retrieved user.
     */
    @GetMapping(UserEndpoints.WITH_ID)
    public ResponseEntity<UserDto> getUser(@PathVariable UUID userId) {
        LOGGER.debug("Fetching user with ID: {}", userId);
        UserDto user = userService.getUser(userId);

        if (user == null) {
            LOGGER.debug("User not found for ID: {}", userId);
            return ResponseEntity.noContent().build();
        }

        LOGGER.debug("Fetched user for ID {}: {}", userId, user);
        return ResponseEntity.ok(user);
    }

    /*
     * Gets the decks of a user.
     * @param userId The ID of the user whose decks to retrieve.
     * @return The decks of the user.
     */
    @GetMapping(UserEndpoints.USER_DECKS)
    public List<DeckDto> getUserDecks(@PathVariable UUID userId) {
        LOGGER.debug("Fetching decks for user with ID: {}", userId);
        List<DeckDto> decks = userService.getUserDecks(userId);
        
        LOGGER.debug("Fetched {} decks for user with ID: {}", decks != null ? decks.size() : 0, userId);
        return decks;
    }
}
