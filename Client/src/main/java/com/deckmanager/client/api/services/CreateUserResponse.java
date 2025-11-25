package com.deckmanager.client.api.services;

import java.util.Map;

import com.deckmanager.client.dto.UserDto;
import com.fasterxml.jackson.annotation.JsonCreator;

public class CreateUserResponse {
    private final String name;
    private final String preferredUsername;
    private final String picture;
    private final String email;
    private final Boolean emailVerified;
    private final String updatedAt;
    private final String auth0Identifier;
    private final Map<String, Object> additionalProperties;

    @JsonCreator
    public CreateUserResponse(String name, String preferredUsername, String picture, String email, Boolean emailVerified, String updatedAt, String auth0Identifier, Map<String, Object> additionalProperties) {
        this.name = name;
        this.preferredUsername = preferredUsername;
        this.picture = picture;
        this.email = email;
        this.emailVerified = emailVerified;
        this.updatedAt = updatedAt;
        this.auth0Identifier = auth0Identifier;
        this.additionalProperties = additionalProperties;
    }

    public UserDto toDto() {
        return new UserDto(name, preferredUsername, picture, email, emailVerified, updatedAt, auth0Identifier, additionalProperties);
    }
}
