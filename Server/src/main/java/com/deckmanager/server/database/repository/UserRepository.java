package com.deckmanager.server.database.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import com.deckmanager.server.database.models.UserModel;

/*
 * Provides database access for UserModel entities.
 */
public interface UserRepository extends JpaRepository<UserModel, UUID> {

    /*
     * Finds all users by their Auth0 identifier.
     * There should normally be exactly one, but we return a list
     * so the service layer can gracefully handle any historical duplicates.
     *
     * @param auth0UserId The Auth0 identifier of the user.
     * @return All users with the specified Auth0 identifier.
     */
    java.util.List<UserModel> findAllByAuth0Identifier(String auth0UserId);
}