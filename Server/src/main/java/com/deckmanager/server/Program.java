package com.deckmanager.server;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.jdbc.core.JdbcTemplate;

import com.deckmanager.server.api.dto.CardDto;
import com.deckmanager.server.api.services.CardService;
import com.deckmanager.server.api.services.exception.CardServiceException;

@SpringBootApplication
public class Program {

    private static final Logger LOGGER = LoggerFactory.getLogger(Program.class);

    @Value("${spring.datasource.url}")
    private String datasourceUrl;

    @Value("${spring.datasource.username}")
    private String datasourceUsername;

    @Value("${spring.datasource.password}")
    private String datasourcePassword;


    public static void main(String[] args) {

        if (!validateProperties())
            return;

        SpringApplication.run(Program.class, args);
    }

    private static boolean validateProperties() {
        var dbUrl = System.getenv("DB_URL");

        if (dbUrl == null) {
            System.err.println("❌ ERROR: Missing required environment variable DB_URL");
            System.exit(1);
            return false;
        }

        if (!dbUrl.startsWith("jdbc")) {
            System.err.println("❌ ERROR: DB_URL must start with 'jdbc'");
            System.exit(1);
            return false;
        }

        if (System.getenv("DB_USER") == null) {
            System.err.println("❌ ERROR: Missing required environment variable DB_USER");
            System.exit(1);
            return false;
        }

        if (System.getenv("DB_PASSWORD") == null) {
            System.err.println("❌ ERROR: Missing required environment variable DB_PASSWORD");
            System.exit(1);
            return false;
        }

        return true;
    }

    /**
     * Simple startup hook that fetches a sample card from Scryfall and prints it
     * to the console so you can verify the integration works.
     */
    @Bean
    public CommandLineRunner cardFetchDemo(CardService cardService) {
        return args -> {
            try {
                CardDto card = cardService.getCardByExactName("Lightning Bolt");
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

    @Bean
    public CommandLineRunner testDatabaseConnection(JdbcTemplate jdbc) {
        return args -> {
            try {
                Integer result = jdbc.queryForObject("SELECT 1", Integer.class);
                System.out.println("✅ Database connection OK, result = " + result);
            } catch (Exception e) {
                System.out.println("❌ Database connection FAILED: " + e.getMessage());
            }
        };
    }
}
