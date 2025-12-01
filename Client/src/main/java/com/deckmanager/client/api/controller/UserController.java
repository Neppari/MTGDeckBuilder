package com.deckmanager.client.api.controller;

import com.deckmanager.client.dto.DeckDto;
import com.deckmanager.client.dto.UserDto;
import com.deckmanager.client.api.controller.payloads.UserPayload;
import com.deckmanager.client.api.endpoints.UserEndpoints;
import com.deckmanager.client.api.services.UserService;

import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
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
     * Logs out the currently logged-in user.
     * In a stateless JWT setup, logout is handled by Auth0; this endpoint is a no-op.
     */
    @PostMapping(UserEndpoints.ClientEndpoints.LOGOUT)
    public ResponseEntity<Void> logOutUser() {
        LOGGER.debug("Logout requested - stateless JWT, nothing to invalidate server-side.");
        return ResponseEntity.noContent().build();
    }

    /*
     * Logs in a user.
     * @param payload The user payload containing user information (currently unused).
     * @return 200 OK on success; body is unused by the client.
     */
    @PostMapping(UserEndpoints.ClientEndpoints.LOGIN)
    public ResponseEntity<Void> loginUser(@AuthenticationPrincipal Jwt jwt, @RequestBody UserPayload payload) {
        LOGGER.debug("Logging in user with JWT subject: {} and payload: {}", jwt.getSubject(), payload);

        // Ensure the Auth0 user exists in the Server DB; rely on validated JWT for identity.
        userService.ensureUserExists(
            jwt.getSubject(),
            jwt.getClaimAsString("name"),
            jwt.getClaimAsString("email")
        );

        LOGGER.debug("User ensured in Server DB for subject: {}", jwt.getSubject());
        return ResponseEntity.ok().build();

    }

    /*
     * Gets the decks of a specific user by ID.
     * Primarily intended for internal/admin or testing scenarios.
     */
    @GetMapping(UserEndpoints.USER_DECKS)
    public DeckDto[] getUserDecks(@PathVariable UUID userId) {
        LOGGER.debug("Fetching decks for user with ID: {}", userId);
        DeckDto[] decks = userService.getUserDecks(userId);
        
        LOGGER.debug("Fetched {} decks for user with ID: {}", decks != null ? decks.length : 0, userId);
        return decks;
    }

    /*
     * Gets the decks of the currently logged-in user.
     * The browser does not supply a user ID; we derive it from the server-side session.
     */
    @GetMapping("/me/decks")
    public ResponseEntity<DeckDto[]> getCurrentUserDecks(@AuthenticationPrincipal Jwt jwt) {
        // Derive the current user from the validated JWT and ensure they exist in the Server DB.
        UserDto currentUser = userService.ensureUserExists(
            jwt.getSubject(),
            jwt.getClaimAsString("name"),
            jwt.getClaimAsString("email")
        );
        UUID userId = currentUser.getId();

        LOGGER.debug("Fetching decks for current user with ID: {}", userId);
        DeckDto[] decks = userService.getUserDecks(userId);
        LOGGER.debug("Fetched {} decks for current user with ID: {}", decks != null ? decks.length : 0, userId);

        return ResponseEntity.ok(decks);
    }
}
