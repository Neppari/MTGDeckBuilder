package com.deckmanager.server.configuration;

import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

import java.time.Duration;

@Configuration
public class HttpClientConfig {

    private static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(5);

    @Bean
    public RestTemplate restTemplate(RestTemplateBuilder builder) {
        return builder
                .requestFactory(() -> {
                    SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
                    int timeoutMillis = (int) DEFAULT_TIMEOUT.toMillis();
                    factory.setConnectTimeout(timeoutMillis);
                    factory.setReadTimeout(timeoutMillis);
                    return factory;
                })
                .build();
    }
}

