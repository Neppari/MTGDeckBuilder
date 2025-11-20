package com.deckmanager.client.api.services;

import java.time.Duration;
import java.time.Instant;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.deckmanager.client.api.controller.payloads.UserPayload;
import com.deckmanager.client.api.endpoints.UserEndpoints;
import com.deckmanager.client.dto.DeckDto;
import com.deckmanager.client.dto.SessionDataDto;
import com.deckmanager.client.dto.UserDto;

import org.springframework.web.client.RestTemplate;

@Service
public class UserService {

    private static final Logger LOGGER = LoggerFactory.getLogger(UserService.class);

    private SessionDataDto session = null;
    private final RestTemplate restTemplate;

    public UserService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    /*
     * Checks if a user is currently logged in.
     * @return true if a user is logged in, false otherwise.
     */
    public boolean IsUserLoggedIn() {
        return session != null;
    }

    /*
     * Gets the current user session.
     * @return The current session data.
     */
    public SessionDataDto getUserSession() {
        return session;
    }

    /*
     * Logs out the current user.
     */
    public void logOutUser() {
        session = null;
    }

    /*
     * Gets the logged-in user's information.
     * @return The logged-in user's data.
     */
    public UserDto getLoggedInUser() {
        if (session == null) {
            throw new RuntimeException("No user is logged in.");
        }

        boolean isExpired = session.getExpiry().isBefore(Instant.now());

        if (isExpired) {
            // TODO: Refresh token instead
            throw new RuntimeException("User session has expired.");
        }

        return session.getUser();
    }

    /*
     * Logs in a user.
     * @param user The user to log in.
     * @return The access token for the logged-in user.
     */
    public String loginUser(UserDto user) {
        // (Optional) Verify ID token signature via Auth0’s public key
        // For now, trust the payload if you're in a closed environment

        // TODO: Replace with token from Auth0. This shouldn't be randomly generated since we want to compare against it (actually the secret) to see if it's valid.
        String accessToken = UUID.randomUUID().toString();

        ResponseEntity<String> response = restTemplate.postForEntity(
            UserEndpoints.getServerBase(),
            new UserPayload(user),
            String.class);

        if (!response.getStatusCode().is2xxSuccessful()) {
            LOGGER.error("Failed to create or login user. Status code: {}", response.getStatusCode());
            throw new RuntimeException("Failed to create or login user.");
        }

        session = new SessionDataDto(
            accessToken, 
            user,
            Instant.now().plus(Duration.ofHours(2))
        );

        return accessToken;
    }

    /*
     * Fetches decks for a given user.
     * @param userId The ID of the user whose decks are to be fetched.
     * @return An array of DeckDto representing the user's decks.
     */
    public DeckDto[] getUserDecks(UUID userId) {

        ResponseEntity<DeckDto[]> response = restTemplate.postForEntity(
            UserEndpoints.getServerBase() + UserEndpoints.USER_DECKS.replace("{userId}", userId.toString()),
            null,
            DeckDto[].class);

        if (!response.getStatusCode().is2xxSuccessful())
        {
            LOGGER.error("Failed to fetch decks for user with ID: {}. Status code: {}", userId, response.getStatusCode());
            throw new RuntimeException("Failed to fetch user decks.");
        }

        DeckDto[] decks = response.getBody();

        if (decks == null) {
            LOGGER.error("No decks found for user with ID: {}", userId);
            throw new RuntimeException("Failed to fetch user decks: Response body is null.");
        }

        LOGGER.info("Successfully fetched {} decks for user with ID: {}", decks.length, userId);
        return decks;
    }

}
