package io.shipink.model;

public class HeavyLoadFee {
    private Double minKg;
    private Double maxKg;
    private Double minDesi;
    private Double maxDesi;
    private Double price;

    public Double getMinKg() {
        return minKg;
    }

    public HeavyLoadFee setMinKg(Double minKg) {
        this.minKg = minKg;
        return this;
    }

    public Double getMaxKg() {
        return maxKg;
    }

    public HeavyLoadFee setMaxKg(Double maxKg) {
        this.maxKg = maxKg;
        return this;
    }

    public Double getMinDesi() {
        return minDesi;
    }

    public HeavyLoadFee setMinDesi(Double minDesi) {
        this.minDesi = minDesi;
        return this;
    }

    public Double getMaxDesi() {
        return maxDesi;
    }

    public HeavyLoadFee setMaxDesi(Double maxDesi) {
        this.maxDesi = maxDesi;
        return this;
    }

    public Double getPrice() {
        return price;
    }

    public HeavyLoadFee setPrice(Double price) {
        this.price = price;
        return this;
    }
}
