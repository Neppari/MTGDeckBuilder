package com.deckmanager.server.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    // TODO: If access token is missing / invalid, return 401 Unauthorized

    // TODO: Inside the server and client, add a api filter that reads the Authorization header Bearer token and reads the sub (userid)
    // this id needs to be mapped to the objects stored in the database so we are sure who is able to access a given resource

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // Disable default login page
            .authorizeHttpRequests(auth -> auth
                //.requestMatchers("/public/**").permitAll()
                //.anyRequest().authenticated()
                .requestMatchers(
                    "/v3/api-docs/**",
                    "/swagger-ui.html",
                    "/swagger-ui/**"
                ).permitAll()
                .anyRequest().permitAll()
            );
            //.oauth2ResourceServer(oauth2 -> oauth2.jwt(Customizer.withDefaults())); // Accept JWT bearer tokens only

        return http.build();
    }
}
