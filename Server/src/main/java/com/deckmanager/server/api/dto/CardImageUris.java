package com.deckmanager.server.api.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Image URI references from the Scryfall API.
 *
 * Implemented as a record for concise, immutable value semantics.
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

