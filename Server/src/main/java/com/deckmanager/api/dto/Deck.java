package com.deckmanager.api.dto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Simple Deck model representing a collection of cards.
 */
public class Deck {
    private Long id;
    private String name;
    private List<Card> cards = new ArrayList<>();

    public Deck() {
    }

    public Deck(Long id, String name, List<Card> cards) {
        this.id = id;
        this.name = name;
        setCards(cards);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Card> getCards() {
        return Collections.unmodifiableList(cards); //doesn't have to be immutable
    }

    public void setCards(List<Card> cards) {
        this.cards = cards != null ? new ArrayList<>(cards) : new ArrayList<>();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Deck deck = (Deck) o;
        return Objects.equals(id, deck.id) && Objects.equals(name, deck.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name);
    }
}
