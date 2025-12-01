package com.deckmanager.client.api.services;

import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.deckmanager.client.dto.DeckDto;
import com.deckmanager.client.dto.UserDto;
import com.deckmanager.client.api.endpoints.UserEndpoints;

import org.springframework.web.client.RestTemplate;

@Service
public class UserService {

    private static final Logger LOGGER = LoggerFactory.getLogger(UserService.class);
    private final RestTemplate restTemplate;

    public UserService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }
    /**
     * Ensures that a user with the given Auth0 identifier exists in the Server DB,
     * creating it if necessary, and returns the corresponding UserDto (with DB id).
     *
     * This method is stateless; callers should derive auth0Identifier and other details
     * from the validated JWT and pass them in.
     */
    public UserDto ensureUserExists(String auth0Identifier, String name, String email) {
        LOGGER.debug("Ensuring user exists for auth0Identifier: {}", auth0Identifier);

        UserDto user = new UserDto();
        user.setAuth0Identifier(auth0Identifier);
        user.setName(name);
        user.setEmail(email);

        ResponseEntity<CreateUserResponse> response = restTemplate.postForEntity(
            UserEndpoints.getServerBase(),
            new CreateUserRequest(user),
            CreateUserResponse.class
        );

        if (!response.getStatusCode().is2xxSuccessful() || response.getBody() == null) {
            LOGGER.error("Failed to ensure user exists. Status code: {}", response.getStatusCode());
            throw new IllegalStateException("Failed to ensure user exists in Server.");
        }

        LOGGER.debug("User ensured successfully for auth0Identifier: {}", auth0Identifier);
        return response.getBody().toDto();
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
