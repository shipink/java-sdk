package io.shipink.model;

public class ShipmentCarrierSettings {
    private Boolean systemAccount;
    private Double denominator;
    private Boolean isMarketplace;
    private String labelIdRange;
    private Boolean labelSupport;
    private Boolean returnSupport;
    private PaymentTypeSupport paymentType;

    public Boolean getSystemAccount() {
        return systemAccount;
    }

    public ShipmentCarrierSettings setSystemAccount(Boolean systemAccount) {
        this.systemAccount = systemAccount;
        return this;
    }

    public Double getDenominator() {
        return denominator;
    }

    public ShipmentCarrierSettings setDenominator(Double denominator) {
        this.denominator = denominator;
        return this;
    }

    public Boolean isMarketplace() {
        return isMarketplace;
    }

    public ShipmentCarrierSettings setIsMarketplace(Boolean isMarketplace) {
        this.isMarketplace = isMarketplace;
        return this;
    }

    public String getLabelIdRange() {
        return labelIdRange;
    }

    public ShipmentCarrierSettings setLabelIdRange(String labelIdRange) {
        this.labelIdRange = labelIdRange;
        return this;
    }

    public Boolean getLabelSupport() {
        return labelSupport;
    }

    public ShipmentCarrierSettings setLabelSupport(Boolean labelSupport) {
        this.labelSupport = labelSupport;
        return this;
    }

    public Boolean getReturnSupport() {
        return returnSupport;
    }

    public ShipmentCarrierSettings setReturnSupport(Boolean returnSupport) {
        this.returnSupport = returnSupport;
        return this;
    }

    public PaymentTypeSupport getPaymentType() {
        return paymentType;
    }

    public ShipmentCarrierSettings setPaymentType(PaymentTypeSupport paymentType) {
        this.paymentType = paymentType;
        return this;
    }
}
