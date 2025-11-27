package com.deckmanager.client.api.services;

import java.time.Duration;
import java.time.Instant;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.deckmanager.client.dto.DeckDto;
import com.deckmanager.client.dto.SessionDataDto;
import com.deckmanager.client.dto.UserDto;
import com.deckmanager.client.api.endpoints.UserEndpoints;

import org.springframework.web.client.RestTemplate;

@Service
public class UserService {

    private static final Logger LOGGER = LoggerFactory.getLogger(UserService.class);
    private final RestTemplate restTemplate;

    private SessionDataDto session = null;

    public UserService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    /*
     * Checks if a user is currently logged in.
     * @return true if a user is logged in, false otherwise.
     */
    public boolean IsUserLoggedIn() {
        LOGGER.debug("Checking if user is logged in. Session: {}", session);
        boolean loggedIn = session != null;

        LOGGER.debug("Is user logged in: {}", loggedIn);
        return loggedIn;
    }

    /*
     * Logs out the current user.
     */
    public void logOutUser() {
        LOGGER.info("Logging out user. Clearing session: {}", session);
        session = null;
    }

    public void loginUser(UserDto user, String accessToken) {
        LOGGER.debug("Logging in user: {}", user);

        session = new SessionDataDto(
            accessToken, 
            user,
            Instant.now().plus(Duration.ofHours(2))
        );
        LOGGER.info("User logged in. Session created: {}", session);
    }

    /*
     * Gets the logged-in user's information.
     * @return The logged-in user's data.
     */
    public SessionDataDto getLoggedInUserSession() {
        LOGGER.debug("Getting logged-in user. Session: {}", session);
        if (session == null) {
            LOGGER.error("No user is logged in.");
            return null;
        }

        boolean isExpired = session.getExpiry().isBefore(Instant.now());
        if (isExpired) {
            LOGGER.error("User session has expired.");
            return null;
        }

        LOGGER.debug("Returning logged-in user session: {}", session);
        return session;
    }

    public record GetOrCreateByAuth0IdResult(boolean success, String accessToken) {}

    /*
     * Logs in a user.
     * @param user The user to log in.
     * @return Whether the user was created successfully.
     */
    public GetOrCreateByAuth0IdResult getOrCreateByAuth0Id(UserDto user) {
        LOGGER.debug("Logging in user: {}", user);
        // (Optional) Verify ID token signature via Auth0’s public key
        // For now, trust the payload if you're in a closed environment

        ResponseEntity<CreateUserResponse> response = restTemplate.postForEntity(
            UserEndpoints.getServerBase(),
            new CreateUserRequest(user),
            CreateUserResponse.class);

        if (!response.getStatusCode().is2xxSuccessful()) {
            LOGGER.error("Failed to log in or create user. Status code: {}", response.getStatusCode());
            return new GetOrCreateByAuth0IdResult(false, null);
        }

        LOGGER.debug("User posted to server successfully.");
        UserDto fetchedUser = response.getBody().toDto();

        // TODO: Replace with token from Auth0. This shouldn't be randomly generated since we want to compare against it (actually the secret) to see if it's valid.
        String accessToken = UUID.randomUUID().toString();
        loginUser(fetchedUser, accessToken);

        return new GetOrCreateByAuth0IdResult(true, accessToken);
    }

    /*
     * Fetches decks for a given user.
     * @param userId The ID of the user whose decks are to be fetched.
     * @return An array of DeckDto representing the user's decks.
     */
    public DeckDto[] getUserDecks(UUID userId) {

        LOGGER.info("Fetching decks for user with ID: {}", userId);
        ResponseEntity<DeckDto[]> response = restTemplate.getForEntity(
            UserEndpoints.getServerBase() + UserEndpoints.userDecksWithId(userId.toString()),
            DeckDto[].class);

        if (!response.getStatusCode().is2xxSuccessful())
        {
            LOGGER.error("Failed to fetch decks for user with ID: {}. Status code: {}", userId, response.getStatusCode());
            return null;
        }

        DeckDto[] decks = response.getBody();
        if (decks == null) {
            LOGGER.error("Failed to fetch decks for user with ID: {}. Response body is null.", userId);
            return null;
        }

        LOGGER.info("Found {} decks for user with ID: {}", decks.length, userId);
        return decks;
    }

}
