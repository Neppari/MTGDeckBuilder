package com.deckmanager.controller;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    // TODO: This should be only a single session. Only one user can be logged in at a time.
    private final Map<String, SessionData> sessions = new ConcurrentHashMap<>();

    @PostMapping("/logout")
    public String Test()
    {
        return "Test endpoint reached";
    }

    @PostMapping("/login")
    public Map<String, String> createSession(@RequestBody UserPayload payload) {
        // (Optional) Verify ID token signature via Auth0’s public key
        // For now, trust the payload if you're in a closed environment

        // TODO: Replace with token from Auth0?
        String localToken = UUID.randomUUID().toString();
        User user = payload.getUser();

        // TODO: User logs in, state is contained within ui, transfer it to the client, return a accessToken for future requests.
        // TODO: If access token is missing / invalid, return 401 Unauthorized

        // TODO: Add user to database if not exists -> Make a call to a endpoint in the server with 'UserPayload'

        System.out.println(user.toString());

        sessions.put(localToken, new SessionData(
                user.getSub(),
                user.getEmail(),
                user.getName(),
                Instant.now().plus(Duration.ofHours(2))
        ));

        return Map.of("accessToken", localToken);
    }

    public static class UserPayload {
        private User user;

        public UserPayload(User user) {
            this.user = user;
        }

        public User getUser() {
            return user;
        }
    }

    public static class User {
        private String sub;
        private String email;
        private String name;

        public User(String sub, String email, String name) {
            this.sub = sub;
            this.email = email;
            this.name = name;
        }

        @Override
        public String toString() {
            return "sub: " + sub + ", email: " + email + ", name: " + name;
        }

        public String getSub() {
            return sub;
        }

        public String getEmail() {
            return email;
        }

        public String getName() {
            return name;
        }
    }

    public static class SessionData {
        private String sub;
        private String email;
        private String name;
        public Instant expiry;

        public SessionData(String sub, String email, String name, Instant expiry) {
            this.sub = sub;
            this.email = email;
            this.name = name;
            this.expiry = expiry;
        }

        public String getSub() {
            return sub;
        }

        public String getEmail() {
            return email;
        }

        public String getName() {
            return name;
        }

        public Instant getExpiry() {
            return expiry;
        }
    }
}
