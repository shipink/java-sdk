package io.shipink.model;

import java.util.List;

/** The body of POST /rates. Warehouse id, recipient and packages are required. */
public class RateRequest {
    private List<String> paymentType;
    private List<Package> packages;
    private List<RateRecipient> recipient;
    private String warehouseId;
    private Boolean isReturn;
    private String incoterm;
    private String salesChannelAccountId;

    /** List only the services that support these payment types; see PaymentType. */
    public List<String> getPaymentType() {
        return paymentType;
    }

    public RateRequest setPaymentType(List<String> paymentType) {
        this.paymentType = paymentType;
        return this;
    }

    public List<Package> getPackages() {
        return packages;
    }

    public RateRequest setPackages(List<Package> packages) {
        this.packages = packages;
        return this;
    }

    /** A list in the API; put one recipient in it. */
    public List<RateRecipient> getRecipient() {
        return recipient;
    }

    public RateRequest setRecipient(List<RateRecipient> recipient) {
        this.recipient = recipient;
        return this;
    }

    public String getWarehouseId() {
        return warehouseId;
    }

    public RateRequest setWarehouseId(String warehouseId) {
        this.warehouseId = warehouseId;
        return this;
    }

    public Boolean isReturn() {
        return isReturn;
    }

    public RateRequest setIsReturn(Boolean isReturn) {
        this.isReturn = isReturn;
        return this;
    }

    /** International shipments only; see Incoterm. */
    public String getIncoterm() {
        return incoterm;
    }

    public RateRequest setIncoterm(String incoterm) {
        this.incoterm = incoterm;
        return this;
    }

    /** For marketplace orders (e.g. Trendyol). */
    public String getSalesChannelAccountId() {
        return salesChannelAccountId;
    }

    public RateRequest setSalesChannelAccountId(String salesChannelAccountId) {
        this.salesChannelAccountId = salesChannelAccountId;
        return this;
    }
}
