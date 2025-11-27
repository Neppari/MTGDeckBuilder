package com.deckmanager.server.database.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import com.deckmanager.server.database.models.UserModel;

/*
 * Provides database access for AppUserModel entities.
 */
public interface UserRepository extends JpaRepository<UserModel, UUID> {
    
    /*
     * Finds a user by their Auth0 identifier.
     * @param auth0UserId The Auth0 identifier of the user.
     * @return The user with the specified Auth0 identifier.
     */
    UserModel findByAuth0Identifier(String auth0UserId);
}