package com.deckmanager.client.api.controller.payloads;

import com.deckmanager.client.dto.UserDto;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Currently unused for identity (which is taken from the validated JWT),
 * but kept as an extension point for passing additional user metadata if needed.
 */
public class UserPayload {
    private UserDto user;

    public UserPayload() {}
    
    @JsonCreator
    public UserPayload(@JsonProperty("user") UserDto user) {
        this.user = user;
    }

    public UserDto getUser() {
        return user;
    }

    public void setUser(UserDto user) {
        this.user = user;
    }
}