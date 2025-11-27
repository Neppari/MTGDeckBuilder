package com.deckmanager.client.api.controller;

import com.deckmanager.client.dto.DeckDto;
import com.deckmanager.client.dto.SessionDataDto;
import com.deckmanager.client.dto.UserDto;
import com.deckmanager.client.api.controller.payloads.UserPayload;
import com.deckmanager.client.api.endpoints.UserEndpoints;
import com.deckmanager.client.api.services.UserService;
import com.deckmanager.client.api.services.UserService.GetOrCreateByAuth0IdResult;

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
     * Logs out the currently logged-in user.
     */
    @PostMapping(UserEndpoints.ClientEndpoints.LOGOUT)
    public ResponseEntity<String> logOutUser()
    {
        // TODO: Validate if the user that is trying to log out is actually the one that is logged in
        // We need to do this to avoid CSRF attacks
        SessionDataDto loggedinUserSessionData = userService.getLoggedInUserSession();
        String loggedInUserAuth0Id = loggedinUserSessionData.getUser().getAuth0Identifier();
        String requestUserAuth0Id = loggedInUserAuth0Id; // Placeholder for user ID extraction logic

        if (loggedinUserSessionData == null || !loggedInUserAuth0Id.equals(requestUserAuth0Id)) {
            LOGGER.warn("Attempt to log out a user that is not logged in or does not match the session user.");
            return ResponseEntity.status(403).body("Invalid logout attempt.");
        }

        LOGGER.debug("Logging out user");
        userService.logOutUser();

        LOGGER.debug("User logged out");
        return ResponseEntity.ok("User logged out successfully.");
    }

    /*
     * Logs in a user.
     * @param payload The user payload containing user information.
     * @return The access token of the logged-in user.
     */
    @PostMapping(UserEndpoints.ClientEndpoints.LOGIN)
    public ResponseEntity<String> loginUser(@RequestBody UserPayload payload) {
        LOGGER.debug("Logging in user with payload: {}", payload);
        
        UserDto payloadUser = payload.getUser();
        CheckExistingLoginResult existingLogin = checkExistingLogin(payloadUser);
        
        if (existingLogin.userIsLoggedIn()) {
            LOGGER.debug("User is already logged in. Returning existing access token.");
            return ResponseEntity.ok(existingLogin.accessToken());
        }

        LOGGER.debug("No user is currently logged in. Proceeding with login..");
        GetOrCreateByAuth0IdResult getOrCreateByAuth0IdResult = userService.getOrCreateByAuth0Id(payloadUser);

        if (!getOrCreateByAuth0IdResult.success()) {
            LOGGER.error("Failed to get or create user.");
            return ResponseEntity.status(500).body("Failed to get or create user.");
        }

        LOGGER.debug("User logged in.");
        return ResponseEntity.ok(getOrCreateByAuth0IdResult.accessToken());

    }

    private record CheckExistingLoginResult(boolean userIsLoggedIn, String accessToken, String errorMessage) { }

    private CheckExistingLoginResult checkExistingLogin(UserDto user) {
        SessionDataDto loggedInUserSession = userService.getLoggedInUserSession();
        if (loggedInUserSession == null) {
            LOGGER.debug("No user is currently logged in.");
            return new CheckExistingLoginResult(false, null, null);
        }

        UserDto loggedInUser = loggedInUserSession.getUser();
        boolean userIdsMatch = loggedInUser.getAuth0Identifier().equals(user.getAuth0Identifier());

        // TODO: Compare access tokens properly
        // String payloadAccessToken = "";
        // boolean tokensMatch = loggedInUserSession.getAccessToken().equals(payloadAccessToken);

        if (userIdsMatch) { // && tokensMatch) {
            // User is already logged in
            LOGGER.debug("User already logged in: {}", loggedInUser);
            return new CheckExistingLoginResult(true, loggedInUserSession.getAccessToken(), null);
        }

        LOGGER.warn("Another user is already logged in. Logout first before logging in with another user.");
        return new CheckExistingLoginResult(false, null, "Another user is already logged in. Logout first before logging in with another user.");
    }

    /*
     * Gets the decks of a user.
     * @param userId The ID of the user whose decks to retrieve.
     * @return The decks of the user.
     */
    @GetMapping(UserEndpoints.USER_DECKS)
    public DeckDto[] getUserDecks(@PathVariable UUID userId) {
        LOGGER.debug("Fetching decks for user with ID: {}", userId);
        DeckDto[] decks = userService.getUserDecks(userId);
        
        LOGGER.debug("Fetched {} decks for user with ID: {}", decks != null ? decks.length : 0, userId);
        return decks;
    }
}
