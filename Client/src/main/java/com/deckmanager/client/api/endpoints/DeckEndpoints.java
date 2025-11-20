package com.deckmanager.client.api.endpoints;

// Deck related REST API endpoints.
public class DeckEndpoints extends Routes {

    public static final String BASE = "/api/decks";

    // Gets the URL for the Server decks REST endpoint.
    public static String getServerBase() {
        return Routes.getServerUri() + BASE;
    }

    public static final String WITH_ID = "/{deckId}"; 
    public static final String withId(String deckId) { return "/" + deckId; }
}
