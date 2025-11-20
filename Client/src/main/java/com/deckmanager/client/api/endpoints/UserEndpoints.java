package com.deckmanager.client.api.endpoints;

// User related REST API endpoints.
public class UserEndpoints extends Routes {

    public static final String BASE = "/api/users";

    // Gets the URL for the Server users REST endpoint.
    public static String getServerBase() {
        return Routes.getServerUri() + BASE;
    }

    public static final String USER_DECKS = "/{userId}/decks";

    public class ClientEndpoints {
        public static final String LOGIN = "/login";
        public static final String LOGOUT = "/logout";
    }

}
