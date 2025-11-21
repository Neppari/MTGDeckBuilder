package com.deckmanager.server.api.endpoints;

public class ScryfallEndpoints {
    public static final String BASE_URL = "https://api.scryfall.com";
    public static final String CARD_BY_NAME_URL = BASE_URL + "/cards/named?exact={name}";
    public static final String CARD_BY_ID_URL = BASE_URL + "/cards/{id}";
    public static final String RANDOM_CARD_URL = BASE_URL + "/cards/random";
}
