package com.deckmanager.client.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // Disable default login page
            .authorizeHttpRequests(auth -> auth
                //.requestMatchers("/public/**").permitAll()
                //.anyRequest().authenticated()
                .anyRequest().permitAll()
            );
            //.oauth2ResourceServer(oauth2 -> oauth2.jwt(Customizer.withDefaults())); // Accept JWT bearer tokens only

            // TODO: If access token is missing / invalid, return 401 Unauthorized

        return http.build();
    }
}
