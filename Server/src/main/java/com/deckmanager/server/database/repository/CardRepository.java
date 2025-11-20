package com.deckmanager.server.database.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.deckmanager.server.database.models.CardModel;

public interface CardRepository extends JpaRepository<CardModel, UUID> {
    CardModel findByScryfallId(String scryfallId);
}