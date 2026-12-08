package io.shipink.model;

/** Who pays, or what is collected on delivery. Set it on a shipment to make it cash on delivery. */
public class ShipmentPayment {
    private String currency;
    private Double amount;
    private String type;

    /** Defaults to the order currency. */
    public String getCurrency() {
        return currency;
    }

    public ShipmentPayment setCurrency(String currency) {
        this.currency = currency;
        return this;
    }

    /** Amount to collect from the recipient. */
    public Double getAmount() {
        return amount;
    }

    public ShipmentPayment setAmount(Double amount) {
        this.amount = amount;
        return this;
    }

    /** See PaymentType. */
    public String getType() {
        return type;
    }

    public ShipmentPayment setType(String type) {
        this.type = type;
        return this;
    }
}
