package com.deckmanager.client.api.endpoints;

import org.springframework.lang.NonNull;

// Deck related REST API endpoints.
public class CardEndpoints extends Routes {

    public static final String BASE = "/api/cards";

    // Gets the URL for the Server cards REST endpoint.
    @NonNull
    public static String getServerBase() {
        return Routes.getServerUri() + BASE;
    }

    public static final String RANDOM = "/random";
    public static final String WITH_SCRYFALL_ID = "/{scryfallId}";
    public static final String named(String exactName) { return "/named?exact=" + exactName; }

    public static final String WITH_ID = "/{cardId}"; 
    public static final String withId(String cardId) { return "/" + cardId; }
}
