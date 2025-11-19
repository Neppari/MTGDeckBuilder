package com.deckmanager.api.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.deckmanager.api.dto.Card;
import com.deckmanager.api.dto.Deck;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class DeckService {

    private static final Logger LOGGER = LoggerFactory.getLogger(DeckService.class);

    private final ConcurrentMap<Long, Deck> storage = new ConcurrentHashMap<>();
    private final AtomicLong idGen = new AtomicLong(1);
    private final CardService cardService;

    public DeckService(CardService cardService) {
        this.cardService = cardService;
    }

    public List<Deck> findAll() {
        return new ArrayList<>(storage.values());
    }

    public Optional<Deck> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    public Deck create(Deck deck) {
        long id = idGen.getAndIncrement();
        Deck hydrated = new Deck(id, deck.getName(), hydrateCards(deck.getCards()));
        storage.put(id, hydrated);
        return hydrated;
    }

    public Optional<Deck> update(Long id, Deck deck) {
        return Optional.ofNullable(storage.computeIfPresent(id, (k, existing) -> {
            existing.setName(deck.getName());
            if (deck.getCards() != null) {
                existing.setCards(hydrateCards(deck.getCards()));
            }
            return existing;
        }));
    }

    public boolean delete(Long id) {
        return storage.remove(id) != null;
    }

    private List<Card> hydrateCards(List<Card> requestedCards) {
        if (requestedCards == null || requestedCards.isEmpty()) {
            return new ArrayList<>();
        }
        return requestedCards.stream()
                .map(this::hydrateCard)
                .collect(Collectors.toCollection(ArrayList::new));
    }

    private Card hydrateCard(Card candidate) {
        if (candidate == null) {
            throw new IllegalArgumentException("Card reference cannot be null");
        }
        if (StringUtils.hasText(candidate.getId())) {
            return cardService.getCardById(candidate.getId());
        }
        if (StringUtils.hasText(candidate.getName())) {
            return cardService.getCardByExactName(candidate.getName());
        }
        throw new IllegalArgumentException("Card reference must include either an id or a name");
    }
}


