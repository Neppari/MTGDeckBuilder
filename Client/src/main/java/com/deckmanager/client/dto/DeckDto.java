package com.deckmanager.client.dto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * Simple Deck DTO representing a collection of cards.
 */
public class DeckDto {
    private UUID id;
    private String name;
    private List<CardDto> cards = new ArrayList<>();
    // Database user id of the owner. Set on the server / BFF side.
    private UUID userId;

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
    }

    public DeckDto() {
    }

    public DeckDto(String name, List<CardDto> cards) {
        this.name = name;
        setCards(cards);
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<CardDto> getCards() {
        return Collections.unmodifiableList(cards); //doesn't have to be immutable
    }

    public void setCards(List<CardDto> cards) {
        this.cards = cards != null ? new ArrayList<>(cards) : new ArrayList<>();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        
        DeckDto deck = (DeckDto) o;
        return Objects.equals(id, deck.id) && Objects.equals(name, deck.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name);
    }

    @Override
    public String toString() {
        return "DeckDto{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", cards=" + cards +
                ", userId=" + userId +
                '}';
    }

}
