package io.shipink.model;

import java.time.Instant;

public class ShipmentRate {
    private Double estimatedPrice;
    private Double estimatedWeight;
    private Instant estimatedAt;
    private Double actualPrice;
    private Double actualWeight;
    private Double heavyLoadFee;

    /** Excluding VAT. */
    public Double getEstimatedPrice() {
        return estimatedPrice;
    }

    public ShipmentRate setEstimatedPrice(Double estimatedPrice) {
        this.estimatedPrice = estimatedPrice;
        return this;
    }

    public Double getEstimatedWeight() {
        return estimatedWeight;
    }

    public ShipmentRate setEstimatedWeight(Double estimatedWeight) {
        this.estimatedWeight = estimatedWeight;
        return this;
    }

    public Instant getEstimatedAt() {
        return estimatedAt;
    }

    public ShipmentRate setEstimatedAt(Instant estimatedAt) {
        this.estimatedAt = estimatedAt;
        return this;
    }

    /** What the carrier reported, excluding VAT. */
    public Double getActualPrice() {
        return actualPrice;
    }

    public ShipmentRate setActualPrice(Double actualPrice) {
        this.actualPrice = actualPrice;
        return this;
    }

    public Double getActualWeight() {
        return actualWeight;
    }

    public ShipmentRate setActualWeight(Double actualWeight) {
        this.actualWeight = actualWeight;
        return this;
    }

    /** Surcharge, excluding VAT; Shipink agreements only. */
    public Double getHeavyLoadFee() {
        return heavyLoadFee;
    }

    public ShipmentRate setHeavyLoadFee(Double heavyLoadFee) {
        this.heavyLoadFee = heavyLoadFee;
        return this;
    }
}
