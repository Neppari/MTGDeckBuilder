package com.deckmanager.client.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Price information returned by Scryfall.
 *
 * Mirrors the server-side CardPrices DTO so that the client can
 * deserialize card price data coming from the server.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record CardPrices(
        String usd,
        @JsonProperty("usd_foil") String usdFoil,
        @JsonProperty("usd_etched") String usdEtched,
        String eur,
        @JsonProperty("eur_foil") String eurFoil,
        String tix
) { }


