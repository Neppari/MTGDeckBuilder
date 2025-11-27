package com.deckmanager.server.database.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import com.deckmanager.server.database.models.DeckModel;

/*
 * Provides database access for DeckModel entities.
 */
public interface DeckRepository extends JpaRepository<DeckModel, UUID> {
    
    /*
     * Finds decks by the associated user's ID.
     * @param appUserId The ID of the associated user.
     * @return A list of decks belonging to the specified user.
     */
    List<DeckModel> findByUserId(UUID userId);
}