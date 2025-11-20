package com.deckmanager.client.api.controller;

import com.deckmanager.client.api.controller.payloads.UserPayload;
import com.deckmanager.client.api.endpoints.UserEndpoints;
import com.deckmanager.client.api.services.UserService;
import com.deckmanager.client.dto.DeckDto;
import com.deckmanager.client.dto.SessionDataDto;
import com.deckmanager.client.dto.UserDto;

import java.util.UUID;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(UserEndpoints.BASE)
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    /*
     * Logs out the currently logged-in user.
     */
    @PostMapping(UserEndpoints.ClientEndpoints.LOGOUT)
    public void logOutUser()
    {
        // TODO: Validate if the user that is trying to log out is actually the one that is logged in
        // We need to do this to avoid CSRF attacks

        userService.logOutUser();
    }

    /*
     * Logs in a user.
     * @param payload The user payload containing user information.
     * @return The access token of the logged-in user.
     */
    @PostMapping(UserEndpoints.ClientEndpoints.LOGIN)
    public String loginUser(@RequestBody UserPayload payload) {
        if (userService.IsUserLoggedIn()) {

            SessionDataDto loggedInUserSession = userService.getUserSession();
            UserDto loggedInUser = loggedInUserSession.getUser();

            boolean userIdsMatch = loggedInUser.getSub().equals(payload.getUser().getSub());

            // TODO: Compare access tokens properly
            String payloadAccessToken = "";
            boolean tokensMatch = loggedInUserSession.getAccessToken().equals(payloadAccessToken);

            if (userIdsMatch) { // && tokensMatch) {
                // User is already logged in
                return userService.getUserSession().getAccessToken();
            }

            throw new RuntimeException("Another user is already logged in. Logout first before logging in with another user.");
        }

        return userService.loginUser(payload.getUser());
    }

    /*
     * Gets the decks of a user.
     * @param userId The ID of the user whose decks to retrieve.
     * @return The decks of the user.
     */
    @GetMapping(UserEndpoints.USER_DECKS)
    public DeckDto[] getUserDecks(@PathVariable UUID userId) {
        return userService.getUserDecks(userId);
    }
}
