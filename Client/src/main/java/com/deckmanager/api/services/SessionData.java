package com.deckmanager.api.services;

import java.time.Instant;

import com.deckmanager.dto.UserDto;

public class SessionData {
    private Instant expiry;
    private UserDto user;
    private String accessToken;

    public SessionData(String accessToken, UserDto user, Instant expiry) {
        this.expiry = expiry;
        this.user = user;
        this.accessToken = accessToken;
    }

    public Instant getExpiry() {
        return expiry;
    }

    public UserDto getUser() {
        return user;
    }

    public String getAccessToken() {
        return accessToken;
    }
}