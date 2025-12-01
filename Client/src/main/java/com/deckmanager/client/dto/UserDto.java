package com.deckmanager.client.dto;

import java.util.Map;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonProperty;

public class UserDto {
    private UUID id;
    private String name;
    private String nickname;
    private String preferredUsername;
    private String picture;
    private String email;
    private Boolean emailVerified;
    private String updatedAt;

    @JsonProperty("sub")
    private String auth0Identifier;
    private Map<String, Object> additionalProperties;

    public UserDto() { }

    public UserDto(String name, String preferredUsername, String picture, String email, Boolean emailVerified, String updatedAt, String auth0Identifier, Map<String, Object> additionalProperties) {
        this.name = name;
        this.preferredUsername = preferredUsername;
        this.picture = picture;
        this.email = email;
        this.emailVerified = emailVerified;
        this.updatedAt = updatedAt;
        this.auth0Identifier = auth0Identifier;
        this.additionalProperties = additionalProperties;
    }

    @Override
    public String toString() {
        return "UserDto{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", nickname='" + nickname + '\'' +
                ", preferredUsername='" + preferredUsername + '\'' +
                ", email='" + email + '\'' +
                ", emailVerified=" + emailVerified +
                ", updatedAt='" + updatedAt + '\'' +
                '}';
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    // Getters and setters for all fields
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getPreferredUsername() {
        return preferredUsername;
    }

    public void setPreferredUsername(String preferredUsername) {
        this.preferredUsername = preferredUsername;
    }

    public String getPicture() {
        return picture;
    }

    public void setPicture(String picture) {
        this.picture = picture;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Boolean getEmailVerified() {
        return emailVerified;
    }

    public void setEmailVerified(Boolean emailVerified) {
        this.emailVerified = emailVerified;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getAuth0Identifier() {
        return auth0Identifier;
    }

    public void setAuth0Identifier(String auth0Identifier) {
        this.auth0Identifier = auth0Identifier;
    }

    public Map<String, Object> getAdditionalProperties() {
        return additionalProperties;
    }

    public void setAdditionalProperties(Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
    }
}
