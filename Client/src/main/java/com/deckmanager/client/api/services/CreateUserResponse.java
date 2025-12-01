package com.deckmanager.client.api.services;

import java.util.Map;
import java.util.UUID;

import com.deckmanager.client.dto.UserDto;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Mirrors the Server UserDto payload for login/create-user responses.
 * Includes the database UUID so the client can link Auth0 users to DB users.
 */
public class CreateUserResponse {
    private final UUID id;
    private final String name;
    private final String preferredUsername;
    private final String picture;
    private final String email;
    private final Boolean emailVerified;
    private final String updatedAt;
    private final String auth0Identifier;
    private final Map<String, Object> additionalProperties;

    @JsonCreator
    public CreateUserResponse(
            @JsonProperty("id") UUID id,
            @JsonProperty("name") String name,
            @JsonProperty("preferredUsername") String preferredUsername,
            @JsonProperty("picture") String picture,
            @JsonProperty("email") String email,
            @JsonProperty("emailVerified") Boolean emailVerified,
            @JsonProperty("updatedAt") String updatedAt,
            @JsonProperty("auth0Identifier") String auth0Identifier,
            @JsonProperty("additionalProperties") Map<String, Object> additionalProperties) {
        this.id = id;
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
        UserDto dto = new UserDto(name, preferredUsername, picture, email, emailVerified, updatedAt, auth0Identifier, additionalProperties);
        dto.setId(id);
        return dto;
    }
}
