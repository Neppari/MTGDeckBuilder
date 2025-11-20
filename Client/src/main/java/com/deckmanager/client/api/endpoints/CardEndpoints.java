package com.deckmanager.client.api.endpoints;

// Deck related REST API endpoints.
public class CardEndpoints extends Routes {

    public static final String BASE = "/api/cards";

    // Gets the URL for the Server cards REST endpoint.
    public static String getServerBase() {
        return Routes.getServerUri() + BASE;
    }

    public static final String WITH_ID = "/{cardId}"; 
    public static final String withId(String cardId) { return "/" + cardId; }
}
