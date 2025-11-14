package com.example.demo;

import com.example.demo.model.Card;
import com.example.demo.service.CardService;
import com.example.demo.service.exception.CardServiceException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@SpringBootApplication
public class Program {

    private static final Logger LOGGER = LoggerFactory.getLogger(Program.class);

    public static void main(String[] args) {
        SpringApplication.run(Program.class, args);
    }

    /**
     * Basic CORS configuration to enable frontend access during development.
     * Adjust allowed origins and methods as needed.
     */
    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/api/**")
                        .allowedOrigins("*")
                        .allowedMethods("GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS")
                        .allowedHeaders("*");
            }
        };
    }

    /**
     * Simple startup hook that fetches a sample card from Scryfall and prints it
     * to the console so you can verify the integration works.
     */
    @Bean
    public CommandLineRunner cardFetchDemo(CardService cardService) {
        return args -> {
            try {
                Card card = cardService.getCardByExactName("Lightning Bolt");
                String usdPrice = card.getPrices() != null ? card.getPrices().usd() : "n/a";

                System.out.println("=== Scryfall demo card ===");
                System.out.println("Name      : " + card.getName());
                System.out.println("Mana cost : " + card.getManaCost());
                System.out.println("Type line : " + card.getTypeLine());
                System.out.println("Oracle    : " + card.getOracleText());
                System.out.println("Set       : " + card.getSetName());
                System.out.println("Rarity    : " + card.getRarity());
                System.out.println("USD price : " + usdPrice);
                System.out.println("Scryfall  : " + card.getScryfallUri());

                LOGGER.info("Fetched demo card from Scryfall: {} ({}) - ${}", card.getName(), card.getManaCost(), usdPrice);
            } catch (CardServiceException ex) {
                LOGGER.warn("Could not fetch demo card from Scryfall on startup: {}", ex.getMessage());
            } catch (Exception ex) {
                LOGGER.error("Unexpected error while fetching demo card from Scryfall", ex);
            }
        };
    }
}
