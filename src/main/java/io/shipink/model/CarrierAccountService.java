package io.shipink.model;

import java.util.List;

public class CarrierAccountService {
    private String id;
    private String currency;
    private Boolean labelSupport;
    private Boolean returnSupport;
    private PaymentTypeSupport paymentType;
    private List<HeavyLoadFee> heavyLoadFees;

    public String getId() {
        return id;
    }

    public CarrierAccountService setId(String id) {
        this.id = id;
        return this;
    }

    public String getCurrency() {
        return currency;
    }

    public CarrierAccountService setCurrency(String currency) {
        this.currency = currency;
        return this;
    }

    public Boolean getLabelSupport() {
        return labelSupport;
    }

    public CarrierAccountService setLabelSupport(Boolean labelSupport) {
        this.labelSupport = labelSupport;
        return this;
    }

    public Boolean getReturnSupport() {
        return returnSupport;
    }

    public CarrierAccountService setReturnSupport(Boolean returnSupport) {
        this.returnSupport = returnSupport;
        return this;
    }

    public PaymentTypeSupport getPaymentType() {
        return paymentType;
    }

    public CarrierAccountService setPaymentType(PaymentTypeSupport paymentType) {
        this.paymentType = paymentType;
        return this;
    }

    /** Surcharge brackets, excluding VAT. */
    public List<HeavyLoadFee> getHeavyLoadFees() {
        return heavyLoadFees;
    }

    public CarrierAccountService setHeavyLoadFees(List<HeavyLoadFee> heavyLoadFees) {
        this.heavyLoadFees = heavyLoadFees;
        return this;
    }
}
