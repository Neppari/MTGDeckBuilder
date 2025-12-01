package com.deckmanager.client.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    /**
     * Configure this BFF as a stateless OAuth2 resource server that accepts JWT bearer tokens.
     * All application APIs are protected and require a valid Auth0 access token.
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // We use bearer tokens for auth; no server-side login form or CSRF tokens.
            .csrf(AbstractHttpConfigurer::disable)
            .authorizeHttpRequests(auth -> auth
                // Allow OpenAPI / Swagger without auth.
                .requestMatchers(
                    "/v3/api-docs/**",
                    "/swagger-ui.html",
                    "/swagger-ui/**"
                ).permitAll()
                // Allow fetching a random deck without auth (no user context needed).
                .requestMatchers(
                    "/api/decks/random"
                ).permitAll()
                // Protect remaining BFF API endpoints.
                .requestMatchers(
                    "/api/users/login",
                    "/api/users/logout",
                    "/api/users/me/decks",
                    "/api/decks/**"
                ).authenticated()
                // Everything else can remain open (e.g. health checks).
                .anyRequest().permitAll()
            )
            // Accept and validate JWT access tokens issued by Auth0.
            .oauth2ResourceServer(oauth2 -> oauth2.jwt(Customizer.withDefaults()));

        return http.build();
    }
}
