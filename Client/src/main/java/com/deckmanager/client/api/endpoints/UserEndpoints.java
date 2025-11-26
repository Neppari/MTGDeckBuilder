package com.deckmanager.client.api.endpoints;

import org.springframework.lang.NonNull;

// User related REST API endpoints.
public class UserEndpoints extends Routes {

    public static final String BASE = "/api/users";

    // Gets the URL for the Server users REST endpoint.
    @NonNull
    public static String getServerBase() {
        return Routes.getServerUri() + BASE;
    }

    public static final String USER_DECKS = "/{userId}/decks";
    public static final String userDecksWithId(String userId) { return "/" + userId + "/decks"; };

    public class ClientEndpoints {
        public static final String LOGIN = "/login";
        public static final String LOGOUT = "/logout";
    }

}
