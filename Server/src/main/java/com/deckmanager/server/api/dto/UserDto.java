package com.deckmanager.server.api.dto;

import java.util.Map;
import java.util.UUID;

import org.springframework.lang.NonNull;

import com.deckmanager.server.database.models.UserModel;

public class UserDto implements IUserDetails {
    private UUID id;
    private String name;
    private String nickname;
    private String preferredUsername;
    private String picture;
    private String email;
    private Boolean emailVerified;
    private String updatedAt;
    private String auth0Identifier;
    private Map<String, Object> additionalProperties;

    public UserDto() {
    }

    public UserDto(String name, String preferredUsername, String nickname, String picture, String email, Boolean emailVerified, String updatedAt, String auth0Identifier, Map<String, Object> additionalProperties) {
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

    public UserDto(UserModel model) {
        this.id = model.getId();
        this.name = model.getName();
        this.preferredUsername = model.getPreferredUsername();
        this.nickname = model.getNickname();
        this.picture = model.getPicture();
        this.email = model.getEmail();
        this.emailVerified = model.getEmailVerified();
        this.updatedAt = model.getUpdatedAt();
        this.auth0Identifier = model.getAuth0Identifier();
        // this.additionalProperties = model.getAdditionalProperties();
    }

    public String getNickname() {
        return nickname;
    }

    @Override
    public String toString() {
        return "UserDto{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", preferredUsername='" + preferredUsername + '\'' +
                ", picture='" + picture + '\'' +
                ", email='" + email + '\'' +
                ", emailVerified=" + emailVerified +
                ", updatedAt='" + updatedAt + '\'' +
                ", auth0Identifier='" + auth0Identifier + '\'' +
                ", additionalProperties=" + additionalProperties +
                '}';
    }

    // Getters and setters for all fields
    public String getName() {
        return name;
    }

    public String getPreferredUsername() {
        return preferredUsername;
    }

    public String getPicture() {
        return picture;
    }

    public String getEmail() {
        return email;
    }

    public Boolean getEmailVerified() {
        return emailVerified;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public String getAuth0Identifier() {
        return auth0Identifier;
    }

    public Map<String, Object> getAdditionalProperties() {
        return additionalProperties;
    }
    
    public UUID getId() {
        return id;
    }
}
