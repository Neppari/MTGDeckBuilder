package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * Image URI references from the Scryfall API.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class CardImageUris {

    private String small;
    private String normal;
    private String large;
    private String png;

    @JsonProperty("art_crop")
    private String artCrop;

    @JsonProperty("border_crop")
    private String borderCrop;

    public String getSmall() {
        return small;
    }

    public void setSmall(String small) {
        this.small = small;
    }

    public String getNormal() {
        return normal;
    }

    public void setNormal(String normal) {
        this.normal = normal;
    }

    public String getLarge() {
        return large;
    }

    public void setLarge(String large) {
        this.large = large;
    }

    public String getPng() {
        return png;
    }

    public void setPng(String png) {
        this.png = png;
    }

    public String getArtCrop() {
        return artCrop;
    }

    public void setArtCrop(String artCrop) {
        this.artCrop = artCrop;
    }

    public String getBorderCrop() {
        return borderCrop;
    }

    public void setBorderCrop(String borderCrop) {
        this.borderCrop = borderCrop;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CardImageUris that = (CardImageUris) o;
        return Objects.equals(small, that.small) &&
                Objects.equals(normal, that.normal) &&
                Objects.equals(large, that.large) &&
                Objects.equals(png, that.png) &&
                Objects.equals(artCrop, that.artCrop) &&
                Objects.equals(borderCrop, that.borderCrop);
    }

    @Override
    public int hashCode() {
        return Objects.hash(small, normal, large, png, artCrop, borderCrop);
    }
}

