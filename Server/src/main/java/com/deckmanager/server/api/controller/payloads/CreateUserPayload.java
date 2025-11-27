package com.deckmanager.server.api.controller.payloads;

import com.deckmanager.server.api.dto.IUserDetails;
import com.deckmanager.server.api.dto.UserDto;
import java.util.Map;

public class CreateUserPayload implements IUserDetails {
    private final String name;
    private final String preferredUsername;
    private final String nickname;
    private final String picture;
    private final String email;
    private final Boolean emailVerified;
    private final String updatedAt;
    private final String auth0Identifier;
    private final Map<String, Object> additionalProperties;

    public CreateUserPayload(String name, String preferredUsername, String nickname, String picture, String email, Boolean emailVerified, String updatedAt, String auth0Identifier, Map<String, Object> additionalProperties) {
        this.name = name;
        this.preferredUsername = preferredUsername;
        this.nickname = nickname;
        this.picture = picture;
        this.email = email;
        this.emailVerified = emailVerified;
        this.updatedAt = updatedAt;
        this.auth0Identifier = auth0Identifier;
        this.additionalProperties = additionalProperties;
    }

    public String getName() { return name; }
    public String getPreferredUsername() { return preferredUsername; }
    public String getNickname() { return nickname; }
    public String getPicture() { return picture; }
    public String getEmail() { return email; }
    public Boolean getEmailVerified() { return emailVerified; }
    public String getUpdatedAt() { return updatedAt; }
    public String getAuth0Identifier() { return auth0Identifier; }
    public Map<String, Object> getAdditionalProperties() { return additionalProperties; }

    public UserDto toDto() {
        return new UserDto(name, preferredUsername, nickname, picture, email, emailVerified, updatedAt, auth0Identifier, additionalProperties);
    }
}