package com.deckmanager.server.database.models;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import com.deckmanager.server.api.dto.DeckDto;

import jakarta.persistence.*;

/*
 * Represents a deck entity in the database.
 */
@Entity
@Table(name = "decks")
public class DeckModel {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(updatable = false, nullable = false)
    private UUID id;

    private String deckName;

    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id")
    private UserModel user;

    @ManyToMany
    @JoinTable(name = "deck_cards", joinColumns = @JoinColumn(name = "deck_id"), inverseJoinColumns = @JoinColumn(name = "card_id"))
    private Set<CardModel> cards = new HashSet<>();

    public DeckModel() { }

    public DeckModel(DeckDto dto, UserModel user) {
        this.deckName = dto.getName();
        this.user = user;
    }

    public DeckModel(DeckDto dto, UserModel user, Set<CardModel> cards) {
        this.deckName = dto.getName();
        this.user = user;
        this.cards = cards;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return deckName;
    }

    public void setName(String name) {
        this.deckName = name;
    }

    public UserModel getUser() {
        return user;
    }

    public void setUser(UserModel model) {
        this.user = model;
    }

    public void setCards(Set<CardModel> cards) {
        this.cards = cards;
    }

    public Set<CardModel> getCards() {
        return cards;
    }
}