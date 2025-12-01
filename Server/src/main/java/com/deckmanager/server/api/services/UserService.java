package com.deckmanager.server.api.services;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;

import com.deckmanager.server.api.controller.payloads.CreateUserPayload;
import com.deckmanager.server.api.dto.DeckDto;
import com.deckmanager.server.api.dto.UserDto;
import com.deckmanager.server.database.models.UserModel;
import com.deckmanager.server.database.repository.UserRepository;

@Service
public class UserService {

    private static final Logger LOGGER = LoggerFactory.getLogger(UserService.class);
    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    /*
     * Creates a new user. If a user with the same Auth0 identifier already exists, returns the existing user.
     * @param user The user to be created.
     * @return The created user.
     */
    public UserDto createOrFindUser(CreateUserPayload payload) {
        LOGGER.debug("Checking if user exists with payload: {}", payload);
        List<UserModel> existingUsers = repo.findAllByAuth0Identifier(payload.getAuth0Identifier());

        if (!existingUsers.isEmpty()) {
            if (existingUsers.size() > 1) {
                LOGGER.warn("Multiple users ({}) found for auth0Identifier '{}'. Returning the first one.",
                        existingUsers.size(), payload.getAuth0Identifier());
            } else {
                LOGGER.debug("Existing user '{}' found.", existingUsers.get(0).getName());
            }
            return new UserDto(existingUsers.get(0));
        }

        LOGGER.info("No existing user found. Creating new user..");
        UserModel createdUser = repo.save(new UserModel(payload));

        LOGGER.info("User created successfully.");
        return new UserDto(createdUser);
    }

    /*
     * Deletes a user by their ID.
     * @param userId The ID of the user to be deleted.
     */
    public void deleteUser(@NonNull UUID userId) {
        LOGGER.info("Deleting user..");
        Optional<UserModel> user = repo.findById(userId);

        if (!user.isPresent()) {
            LOGGER.error("User not found with ID: " + userId);
            throw new RuntimeException("User not found.");
        }

        repo.delete(user.get());
        LOGGER.info("User deleted successfully.");
    }

    /*
     * Retrieves a user by their ID.
     * @param userId The ID of the user to retrieve.
     * @return The retrieved user.
     */
    public UserDto getUser(@NonNull UUID userId) {
        LOGGER.info("Getting user..");
        Optional<UserModel> user = repo.findById(userId);

        if (!user.isPresent()) {
            LOGGER.debug("User not found with ID: " + userId);
            return null;
        }

        LOGGER.info("User retrieved successfully.");
        return new UserDto(user.get());
    }

    /*
     * Retrieves all decks for a given user.
     * @param userId The ID of the user whose decks are to be retrieved.
     * @return A list of the user's decks.
     */
    public List<DeckDto> getUserDecks(@NonNull UUID userId) {
        LOGGER.info("Retrieving decks for user with ID: {}", userId);
        Optional<UserModel> user = repo.findById(userId);

        if (!user.isPresent()) {
            LOGGER.error("User not found with ID: {}", userId);
            throw new RuntimeException("User not found.");
        }

        List<DeckDto> decks = user.get().getDecks().stream()
                .toList();

        LOGGER.info("Successfully retrieved {} decks for user with ID: {}", decks.size(), userId);
        return decks;
    }
}
