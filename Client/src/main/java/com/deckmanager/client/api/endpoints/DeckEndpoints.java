package com.deckmanager.client.api.endpoints;

import org.springframework.lang.NonNull;

// Deck related REST API endpoints.
public class DeckEndpoints extends Routes {

    public static final String BASE = "/api/decks";
    public static final String RANDOM = "/random";

    // Gets the URL for the Server decks REST endpoint.
    @NonNull
    public static String getServerBase() {
        return Routes.getServerUri() + BASE;
    }

    public static final String WITH_ID = "/{deckId}"; 
    public static final String withId(String deckId) { return "/" + deckId; }

    @NonNull
    public static String random() { return RANDOM; }
}
