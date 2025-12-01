package com.deckmanager.server.api.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.deckmanager.server.api.dto.CardDto;
import com.deckmanager.server.api.dto.DeckDto;

import com.deckmanager.server.database.models.CardModel;
import com.deckmanager.server.database.models.DeckModel;
import com.deckmanager.server.database.models.UserModel;

import com.deckmanager.server.database.repository.CardRepository;
import com.deckmanager.server.database.repository.DeckRepository;
import com.deckmanager.server.database.repository.UserRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class DeckService {

    private static final Logger LOGGER = LoggerFactory.getLogger(DeckService.class);
    private static final int RANDOM_DECK_SIZE = 20;

    private final DeckRepository deckRepository;
    private final CardRepository cardRepository;
    private final UserRepository userRepository;

    private final CardService cardService;

    public DeckService(CardRepository cardRepository, DeckRepository deckRepository, UserRepository userRepository, CardService cardService) {
        this.cardRepository = cardRepository;
        this.deckRepository = deckRepository;
        this.userRepository = userRepository;

        this.cardService = cardService;
    }

    /*
     * Finds all decks.
     * @return A list of all decks.
     */
    public List<DeckDto> findAll() {
        LOGGER.info("Fetching all decks");

        List<DeckDto> result = deckRepository.findAll().stream()
            .map(deckModel -> new DeckDto(deckModel))
            .collect(Collectors.toList());

        LOGGER.debug("Found {} decks", result.size());
        return result;
    }

    /*
     * Finds decks by ID.
     * @param deckId The ID of the deck to find.
     * @return A list of decks with the specified ID.
     */
    public DeckDto findById(UUID deckId) {
        LOGGER.info("Finding deck with id: {}", deckId);
        return deckRepository.findAll().stream()
            .filter(deckModel -> deckModel.getId().equals(deckId))
            .findFirst()
            .map(DeckDto::new)
            .orElse(null);
    }

    /*
     * Creates a new deck.
     * @param deck The deck to be created.
     * @return The created deck.
     */
    public DeckDto create(DeckDto deck) {
        LOGGER.info("Creating new deck: {}", deck.getName());

        Optional<UserModel> user = userRepository.findById(deck.getUserId());
        if (user.isEmpty()) {
            throw new IllegalArgumentException("User with id " + deck.getUserId() + " does not exist.");
        }

        DeckModel model = new DeckModel(deck, user.get());

        for (CardDto card : deck.getCards()) {
            CardModel createdCard = cardRepository.save(new CardModel(card));
            model.getCards().add(createdCard);
        }

        DeckModel created = deckRepository.save(model);
        
        LOGGER.debug("Created deck with id: {}", created.getId());
        return new DeckDto(created);
    }

    /*
     * Creates a new deck with hydrated cards.
     * @param deck The deck to be created.
     * @return A deck with random cards.
     */
    public DeckDto createRandom(DeckDto deck) {
        DeckDto hydrated = new DeckDto(deck.getName(), hydrateCards(deck.getCards()));
        return hydrated;
    }

    /*
     * Creates a deck of randomly selected cards from Scryfall.
     * @return A deck DTO containing 20 random cards.
     */
    public DeckDto getRandomDeck() {
        LOGGER.info("Creating random deck with {} cards", RANDOM_DECK_SIZE);
        List<CardDto> randomCards = new ArrayList<>(RANDOM_DECK_SIZE);

        for (int i = 0; i < RANDOM_DECK_SIZE; i++) {
            randomCards.add(cardService.getRandomCard());
        }

        DeckDto deck = new DeckDto();
        deck.setName("Random Deck");
        deck.setCards(randomCards);

        LOGGER.debug("Created random deck with {} cards", randomCards.size());
        return deck;
    }

    /*
     * Updates an existing deck.
     * @param id The ID of the deck to update.
     * @param deck The deck data to update.
     * @return An Optional containing the updated deck if found, or empty if not found.
     */
    public Optional<DeckDto> update(DeckDto deck) {
        LOGGER.info("Updating deck with id: {}", deck.getId());
        Optional<DeckModel> existingDeckOpt = deckRepository.findById(deck.getId());
        if (existingDeckOpt.isEmpty()) {
            LOGGER.warn("Deck with id {} not found for update", deck.getId());
            return Optional.empty();
        }

        DeckModel existingDeck = existingDeckOpt.get();

        // Update deck name and other properties
        existingDeck.setName(deck.getName());

        // Update cards: clear and add new ones
        existingDeck.getCards().clear();
        for (CardDto cardDto : deck.getCards()) {
            CardModel cardModel = cardRepository.save(new CardModel(cardDto));
            existingDeck.getCards().add(cardModel);
        }

        DeckModel updatedDeck = deckRepository.save(existingDeck);
        LOGGER.debug("Updated deck with id: {}", updatedDeck.getId());
        return Optional.of(new DeckDto(updatedDeck));
    }

    /*
     * Deletes a deck by its ID.
     * @param id The ID of the deck to delete.
     */
    public void delete(@NonNull UUID deckId) {
        LOGGER.info("Deleting deck with id: {}", deckId);
        deckRepository.deleteById(deckId);
        LOGGER.debug("Deleted deck with id: {}", deckId);
    }

    private List<CardDto> hydrateCards(List<CardDto> requestedCards) {
        if (requestedCards == null || requestedCards.isEmpty()) {
            return new ArrayList<>();
        }
        return requestedCards.stream()
                .map(this::hydrateCard)
                .collect(Collectors.toCollection(ArrayList::new));
    }

    private CardDto hydrateCard(CardDto candidate) {
        if (candidate == null) {
            throw new IllegalArgumentException("Card reference cannot be null");
        }
        if (StringUtils.hasText(candidate.getScryfallId())) {
            return cardService.getCardById(candidate.getScryfallId());
        }
        if (StringUtils.hasText(candidate.getName())) {
            return cardService.getCardByExactName(candidate.getName());
        }
        throw new IllegalArgumentException("Card reference must include either an id or a name");
    }
}


