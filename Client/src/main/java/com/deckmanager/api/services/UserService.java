package com.deckmanager.api.services;

import java.time.Duration;
import java.time.Instant;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.deckmanager.api.controller.payloads.UserPayload;
import com.deckmanager.api.endpoints.UserEndpoints;
import com.deckmanager.dto.UserDto;

import org.springframework.web.client.RestTemplate;

@Service
public class UserService {

    private static final Logger LOGGER = LoggerFactory.getLogger(UserService.class);

    private SessionData session = null;
    private final RestTemplate restTemplate;

    public UserService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public boolean IsUserLoggedIn() {
        return session != null;
    }

    public SessionData getUserSession() {
        return session;
    }

    public void logOutUser() {
        session = null;
    }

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

    public String loginUser(UserDto user) {
        // (Optional) Verify ID token signature via Auth0’s public key
        // For now, trust the payload if you're in a closed environment

        // TODO: Replace with token from Auth0. This shouldn't be randomly generated since we want to compare against it (actually the secret) to see if it's valid.
        String accessToken = UUID.randomUUID().toString();

        String url = UserEndpoints.getServerBase() + UserEndpoints.ServerEndpoints.CREATE;
        System.out.println(url);

        restTemplate.postForEntity(
            url,
            new UserPayload(user),
            String.class);


        System.out.println(user.toString());

        session = new SessionData(
            accessToken, 
            user,
            Instant.now().plus(Duration.ofHours(2))
        );

        return accessToken;
    }

    public DeckDto[] getUserDecks(String userId) {

        try {
            var response = restTemplate.postForEntity(
                UserEndpoints.getServerBase() + UserEndpoints.USER_DECKS.replace("{userId}", userId),
                null,
                DeckDto[].class);

            if (response.getBody() == null) {
                LOGGER.error("No decks found for user with ID: {}", userId);
                throw new RuntimeException("Failed to fetch user decks: Response body is null.");
            }

            return response.getBody();
        } catch (Exception e) {
            LOGGER.error("Error fetching decks for user with ID: {}", userId, e);
            throw new RuntimeException("Failed to fetch user decks.", e);
        }
    }

}
