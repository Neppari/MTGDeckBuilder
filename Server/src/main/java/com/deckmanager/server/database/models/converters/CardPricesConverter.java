package com.deckmanager.server.database.models.converters;

import com.deckmanager.server.api.dto.CardPrices;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class CardPricesConverter implements AttributeConverter<CardPrices, String> {
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public String convertToDatabaseColumn(CardPrices attribute) {
        if (attribute == null) {
            return null;
        }
        try {
            return objectMapper.writeValueAsString(attribute);
        } catch (Exception e) {
            throw new IllegalArgumentException("Error converting CardPrices to JSON", e);
        }
    }

    @Override
    public CardPrices convertToEntityAttribute(String dbData) {
        if (dbData == null || dbData.isEmpty()) {
            return null;
        }
        try {
            return objectMapper.readValue(dbData, CardPrices.class);
        } catch (Exception e) {
            throw new IllegalArgumentException("Error converting JSON to CardPrices", e);
        }
    }
}