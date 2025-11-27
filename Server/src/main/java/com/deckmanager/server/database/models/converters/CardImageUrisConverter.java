package com.deckmanager.server.database.models.converters;

import com.deckmanager.server.api.dto.CardImageUris;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class CardImageUrisConverter implements AttributeConverter<CardImageUris, String> {
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public String convertToDatabaseColumn(CardImageUris attribute) {
        if (attribute == null) {
            return null;
        }

        try {
            return objectMapper.writeValueAsString(attribute);
        } catch (Exception e) {
            throw new IllegalArgumentException("Error converting CardImageUris to JSON", e);
        }
    }

    @Override
    public CardImageUris convertToEntityAttribute(String dbData) {
        if (dbData == null || dbData.isEmpty()) {
            return null;
        }

        try {
            return objectMapper.readValue(dbData, CardImageUris.class);
        } catch (Exception e) {
            throw new IllegalArgumentException("Error converting JSON to CardImageUris", e);
        }
    }
}