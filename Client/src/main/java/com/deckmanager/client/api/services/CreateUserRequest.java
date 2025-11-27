package com.deckmanager.client.api.services;
import java.util.Map;

import com.deckmanager.client.dto.UserDto;

public class CreateUserRequest {
    private final String name;
    private final String preferredUsername;
    private final String picture;
    private final String email;
    private final Boolean emailVerified;
    private final String updatedAt;
    private final String auth0Identifier;
    private final Map<String, Object> additionalProperties;

    public CreateUserRequest(UserDto user) {
        this.name = user.getName();
        this.preferredUsername = user.getPreferredUsername();
        this.picture = user.getPicture();
        this.email = user.getEmail();
        this.emailVerified = user.getEmailVerified();
        this.updatedAt = user.getUpdatedAt();
        this.auth0Identifier = user.getAuth0Identifier();
        this.additionalProperties = user.getAdditionalProperties();
    }

    public String getName() { return name; }
    public String getPreferredUsername() { return preferredUsername; }
    public String getPicture() { return picture; }
    public String getEmail() { return email; }
    public Boolean getEmailVerified() { return emailVerified; }
    public String getUpdatedAt() { return updatedAt; }
    public String getAuth0Identifier() { return auth0Identifier; }
    public Map<String, Object> getAdditionalProperties() { return additionalProperties; }
}