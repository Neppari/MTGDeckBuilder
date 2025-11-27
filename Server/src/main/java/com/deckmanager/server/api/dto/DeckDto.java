package com.deckmanager.server.api.dto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

import com.deckmanager.server.database.models.DeckModel;

/**
 * Simple Deck DTO representing a collection of cards.
 */
public class DeckDto {
    private UUID id;
    private String name;
    private List<CardDto> cards = new ArrayList<>();
    private UUID userId;

    public DeckDto() {
    }

    public DeckDto(DeckModel model) {
        this.id = model.getId();
        this.name = model.getName();
        this.userId = model.getUser().getId();

        for (var cardModel : model.getCards()) {
            this.cards.add(new CardDto(cardModel));
        }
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

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(UUID ownerId) {
        this.userId = ownerId;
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
                ", ownerId=" + userId +
                '}';
    }
}
