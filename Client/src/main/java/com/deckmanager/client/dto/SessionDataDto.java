package com.deckmanager.client.dto;

import java.time.Instant;

public class SessionDataDto {
    private Instant expiry;
    private UserDto user;
    private String accessToken;

    public SessionDataDto(String accessToken, UserDto user, Instant expiry) {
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