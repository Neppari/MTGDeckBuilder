package com.example.demo.service;

import com.example.demo.model.Deck;

import java.util.List;
import java.util.Optional;

public interface DeckService {
    List<Deck> findAll();
    Optional<Deck> findById(Long id);
    Deck create(Deck deck);
    Optional<Deck> update(Long id, Deck deck);
    boolean delete(Long id);
}
