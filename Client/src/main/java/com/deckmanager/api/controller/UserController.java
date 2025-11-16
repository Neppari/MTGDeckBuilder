package com.deckmanager.api.controller;

import com.deckmanager.api.controller.payloads.UserPayload;
import com.deckmanager.api.services.DeckDto;
import com.deckmanager.api.services.SessionData;
import com.deckmanager.api.services.UserService;
import com.deckmanager.dto.UserDto;
import com.deckmanager.api.endpoints.UserEndpoints;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(UserEndpoints.BASE)
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping(UserEndpoints.ClientEndpoints.LOGOUT)
    public void logOutUser()
    {
        // TODO: Validate if the user that is trying to log out is actually the one that is logged in
        // We need to do this to avoid CSRF attacks

        userService.logOutUser();
    }

    @PostMapping(UserEndpoints.ClientEndpoints.LOGIN)
    public String loginUser(@RequestBody UserPayload payload) {
        if (userService.IsUserLoggedIn()) {

            SessionData loggedInUserSession = userService.getUserSession();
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

    @GetMapping(UserEndpoints.USER_DECKS)
    public DeckDto[] getUserDecks(@PathVariable String userId) {
        return userService.getUserDecks(userId);
    }
}
