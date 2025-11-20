package com.deckmanager.server.database.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.deckmanager.server.database.models.DeckModel;

public interface DeckRepository extends JpaRepository<DeckModel, UUID> {
    List<DeckModel> findByUserId(UUID userId);
}