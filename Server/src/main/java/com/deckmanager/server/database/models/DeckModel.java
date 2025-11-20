package com.deckmanager.server.database.models;

import java.util.List;
import java.util.UUID;

import com.deckmanager.server.api.dto.DeckDto;

import jakarta.persistence.*;

@Entity
@Table(name = "deck")
public class DeckModel {

    @Id
    @GeneratedValue
    @Column(updatable = false, nullable = false)
    private UUID id;

    private String deckName;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private UserModel user;

    @OneToMany(mappedBy = "deck", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CardModel> cards;

    public DeckModel() { }

    public DeckModel(DeckDto dto) {
        this.deckName = dto.getName();
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return deckName;
    }
}