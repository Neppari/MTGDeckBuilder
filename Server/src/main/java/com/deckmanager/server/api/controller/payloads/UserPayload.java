
package com.deckmanager.server.api.controller.payloads;

import com.deckmanager.server.api.dto.UserDto;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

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