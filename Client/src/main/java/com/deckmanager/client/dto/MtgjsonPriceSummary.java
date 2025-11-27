package com.deckmanager.client.dto;

import java.math.BigDecimal;

/**
 * Lightweight snapshot of MTGJSON price data for a single card,
 * matching the server-side MtgjsonPriceSummary so the client can
 * consume the same JSON structure.
 */
public class MtgjsonPriceSummary {

    private final BigDecimal paperTcgplayer;
    private final BigDecimal paperCardmarket;
    private final BigDecimal paperCardkingdom;
    private final BigDecimal mtgoCardhoarder;

    public MtgjsonPriceSummary(
            BigDecimal paperTcgplayer,
            BigDecimal paperCardmarket,
            BigDecimal paperCardkingdom,
            BigDecimal mtgoCardhoarder
    ) {
        this.paperTcgplayer = paperTcgplayer;
        this.paperCardmarket = paperCardmarket;
        this.paperCardkingdom = paperCardkingdom;
        this.mtgoCardhoarder = mtgoCardhoarder;
    }

    public BigDecimal getPaperTcgplayer() {
        return paperTcgplayer;
    }

    public BigDecimal getPaperCardmarket() {
        return paperCardmarket;
    }

    public BigDecimal getPaperCardkingdom() {
        return paperCardkingdom;
    }

    public BigDecimal getMtgoCardhoarder() {
        return mtgoCardhoarder;
    }
}


