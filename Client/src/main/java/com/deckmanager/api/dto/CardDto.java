package com.deckmanager.api.dto;

import java.util.UUID;

public class CardDto {

    private UUID id;
    private String name;
    private String description;

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }
}