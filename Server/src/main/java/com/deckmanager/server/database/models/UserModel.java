package com.deckmanager.server.database.models;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

import com.deckmanager.server.api.dto.DeckDto;
import com.deckmanager.server.api.dto.UserDto;

import jakarta.persistence.*;

@Entity
@Table(name = "app_user")
public class UserModel {

    @Id
    @GeneratedValue
    @Column(updatable = false, nullable = false)
    private UUID id;

    private String auth0Identifier;

    private String name;
    private String email;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DeckModel> decks;

    public UserModel(UserDto dto) {
        this.auth0Identifier = dto.getSub();
        this.name = dto.getName();
        this.email = dto.getEmail();
    }

    public UserModel() { }

    public UUID getId() {
        return id;
    }

    public String getAuth0Identifier() {
        return auth0Identifier;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public Collection<DeckDto> getDecks() {
        return decks.stream()
            .map(DeckDto::new)
            .toList();
    }
}