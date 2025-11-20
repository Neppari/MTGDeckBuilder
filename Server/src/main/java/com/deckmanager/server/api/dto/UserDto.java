package com.deckmanager.server.api.dto;

import java.util.Map;

import com.deckmanager.server.database.models.UserModel;

public class UserDto {
    private String name;
    private String preferredUsername;
    private String picture;
    private String email;
    private Boolean emailVerified;
    private String gender;
    private String updatedAt;
    private String sub; // TODO: Rename and make sure maps Auth0 user ID (sub is used in OpenID Connect)
    private Map<String, Object> additionalProperties;

    public UserDto() {
    }

    public UserDto(UserModel model) {
        // TODO: Figure out how to map all fields
        this.name = model.getName();
        this.email = model.getEmail();
    }

    @Override
    public String toString() {
        return "name='" + name + ", email='" + email + ", emailVerified=" + emailVerified;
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

    public String getGender() {
        return gender;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public String getSub() {
        return sub;
    }

    public Map<String, Object> getAdditionalProperties() {
        return additionalProperties;
    }
}
