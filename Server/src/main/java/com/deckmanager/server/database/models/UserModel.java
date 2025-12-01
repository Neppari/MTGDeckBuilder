package com.deckmanager.server.database.models;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

import com.deckmanager.server.api.controller.payloads.CreateUserPayload;
import com.deckmanager.server.api.dto.DeckDto;
import com.deckmanager.server.api.dto.UserDto;

import jakarta.persistence.*;

/*
 * Represents an application user entity in the database.
 */
@Entity
@Table(name = "users")
public class UserModel {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(updatable = false, nullable = false)
    private UUID id;

    @Column(updatable = false, nullable = false)
    private String auth0Identifier;

    private String name;
    private String preferredUsername;
    private String nickname;
    private String email;
    private boolean emailVerified;
    private String picture;
    // private Map<String, Object> additionalProperties;
    private String updatedAt;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DeckModel> decks = new ArrayList<>();

    public UserModel(UserDto dto) {
        this.auth0Identifier = dto.getAuth0Identifier();
        this.name = dto.getName();
        this.email = dto.getEmail();
        this.preferredUsername = dto.getPreferredUsername();
        this.nickname = dto.getNickname();
        // Treat a missing/null emailVerified as false to avoid NPEs when persisting.
        this.emailVerified = Boolean.TRUE.equals(dto.getEmailVerified());
        this.picture = dto.getPicture();
        this.updatedAt = dto.getUpdatedAt();
        // this.additionalProperties = dto.getAdditionalProperties();
    }

    public UserModel(CreateUserPayload payload) {
        this.auth0Identifier = payload.getAuth0Identifier();
        this.name = payload.getName();
        this.preferredUsername = payload.getPreferredUsername();
        this.nickname = payload.getNickname();
        this.email = payload.getEmail();
        // Treat a missing/null emailVerified as false (e.g. when the client omits it).
        this.emailVerified = Boolean.TRUE.equals(payload.getEmailVerified());
        this.picture = payload.getPicture();
        this.updatedAt = payload.getUpdatedAt();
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

    public String getPreferredUsername() {
        return preferredUsername;
    }

    public String getPicture() {
        return picture;
    }

    public boolean getEmailVerified() {
        return emailVerified;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public String getNickname() {
        return nickname;
    }

    // public Map<String, Object> getAdditionalProperties() {
    //     return additionalProperties;
    // }
}