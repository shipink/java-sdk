package io.shipink.model;

public class CarrierAccountSettings {
    private Boolean isMarketplace;
    private Double denominator;
    private LabelSettings label;

    public Boolean isMarketplace() {
        return isMarketplace;
    }

    public CarrierAccountSettings setIsMarketplace(Boolean isMarketplace) {
        this.isMarketplace = isMarketplace;
        return this;
    }

    public Double getDenominator() {
        return denominator;
    }

    public CarrierAccountSettings setDenominator(Double denominator) {
        this.denominator = denominator;
        return this;
    }

    public LabelSettings getLabel() {
        return label;
    }

    public CarrierAccountSettings setLabel(LabelSettings label) {
        this.label = label;
        return this;
    }
}
