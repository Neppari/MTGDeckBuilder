package com.deckmanager.server.database.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.deckmanager.server.database.models.UserModel;

public interface UserRepository extends JpaRepository<UserModel, UUID> {
    UserModel findByAuth0Identifier(String auth0UserId);
}