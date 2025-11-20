package com.deckmanager.client.api.endpoints;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Routes {

    private static String serverUri;

    @Value("${spring.application.server.uri}")
    public void setServerUri(String uri) {
        serverUri = uri;
    }

    public static String getServerUri() {
        return serverUri;
    }
}