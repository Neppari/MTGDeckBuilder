package com.deckmanager.api.endpoints;

public class UserEndpoints extends Routes {

    public static final String BASE = "/api/users";

    public static String getServerBase() {
        return Routes.getServerUri() + BASE;
    }

    public static final String USER_DECKS = "/{userId}/decks";

    public class ClientEndpoints {
        public static final String LOGIN = "/login";
        public static final String LOGOUT = "/logout";
    }

    public class ServerEndpoints {
        public static final String CREATE = "/create";
    }

}
