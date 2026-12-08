package io.shipink.model;

public class ShipmentExtras {
    private String signatureConfirmation;
    private Boolean justDocument;
    private Boolean addressValidation;
    private Boolean nightDelivery;
    private Boolean saturdayDelivery;
    private Boolean hasAlcohol;
    private Boolean carbonNeutral;

    public String getSignatureConfirmation() {
        return signatureConfirmation;
    }

    public ShipmentExtras setSignatureConfirmation(String signatureConfirmation) {
        this.signatureConfirmation = signatureConfirmation;
        return this;
    }

    public Boolean getJustDocument() {
        return justDocument;
    }

    public ShipmentExtras setJustDocument(Boolean justDocument) {
        this.justDocument = justDocument;
        return this;
    }

    public Boolean getAddressValidation() {
        return addressValidation;
    }

    public ShipmentExtras setAddressValidation(Boolean addressValidation) {
        this.addressValidation = addressValidation;
        return this;
    }

    public Boolean getNightDelivery() {
        return nightDelivery;
    }

    public ShipmentExtras setNightDelivery(Boolean nightDelivery) {
        this.nightDelivery = nightDelivery;
        return this;
    }

    public Boolean getSaturdayDelivery() {
        return saturdayDelivery;
    }

    public ShipmentExtras setSaturdayDelivery(Boolean saturdayDelivery) {
        this.saturdayDelivery = saturdayDelivery;
        return this;
    }

    public Boolean getHasAlcohol() {
        return hasAlcohol;
    }

    public ShipmentExtras setHasAlcohol(Boolean hasAlcohol) {
        this.hasAlcohol = hasAlcohol;
        return this;
    }

    public Boolean getCarbonNeutral() {
        return carbonNeutral;
    }

    public ShipmentExtras setCarbonNeutral(Boolean carbonNeutral) {
        this.carbonNeutral = carbonNeutral;
        return this;
    }
}
