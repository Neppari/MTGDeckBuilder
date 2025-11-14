package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * Price information returned by Scryfall.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class CardPrices {

    private String usd;

    @JsonProperty("usd_foil")
    private String usdFoil;

    @JsonProperty("usd_etched")
    private String usdEtched;

    private String eur;

    @JsonProperty("eur_foil")
    private String eurFoil;

    private String tix;

    public String getUsd() {
        return usd;
    }

    public void setUsd(String usd) {
        this.usd = usd;
    }

    public String getUsdFoil() {
        return usdFoil;
    }

    public void setUsdFoil(String usdFoil) {
        this.usdFoil = usdFoil;
    }

    public String getUsdEtched() {
        return usdEtched;
    }

    public void setUsdEtched(String usdEtched) {
        this.usdEtched = usdEtched;
    }

    public String getEur() {
        return eur;
    }

    public void setEur(String eur) {
        this.eur = eur;
    }

    public String getEurFoil() {
        return eurFoil;
    }

    public void setEurFoil(String eurFoil) {
        this.eurFoil = eurFoil;
    }

    public String getTix() {
        return tix;
    }

    public void setTix(String tix) {
        this.tix = tix;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CardPrices that = (CardPrices) o;
        return Objects.equals(usd, that.usd) &&
                Objects.equals(usdFoil, that.usdFoil) &&
                Objects.equals(usdEtched, that.usdEtched) &&
                Objects.equals(eur, that.eur) &&
                Objects.equals(eurFoil, that.eurFoil) &&
                Objects.equals(tix, that.tix);
    }

    @Override
    public int hashCode() {
        return Objects.hash(usd, usdFoil, usdEtched, eur, eurFoil, tix);
    }
}

