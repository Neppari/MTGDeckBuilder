package com.deckmanager.server.api.dto;

import java.math.BigDecimal;

/**
 * Lightweight snapshot of MTGJSON price data for a single card, derived from
 * the AllPricesToday.json file.
 *
 * For now this captures today's retail "normal" prices from a few commonly
 * used providers so the frontend can build charts and comparisons later.
 */
public class MtgjsonPriceSummary {

    /**
     * Paper retail price (normal) from TCGplayer, if available.
     */
    private final BigDecimal paperTcgplayer;

    /**
     * Paper retail price (normal) from Cardmarket, if available.
     */
    private final BigDecimal paperCardmarket;

    /**
     * Paper retail price (normal) from Card Kingdom, if available.
     */
    private final BigDecimal paperCardkingdom;

    /**
     * MTGO retail price (normal) from Cardhoarder, if available.
     */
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


