package com.deckmanager.client.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Image URI references from the Scryfall API.
 *
 * Mirrors the server-side CardImageUris DTO so that the client can
 * deserialize image URLs coming from the server.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record CardImageUris(
        String small,
        String normal,
        String large,
        String png,
        @JsonProperty("art_crop") String artCrop,
        @JsonProperty("border_crop") String borderCrop
) { }


