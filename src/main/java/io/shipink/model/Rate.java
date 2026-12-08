package io.shipink.model;

public class Rate {
    private String id;
    private String carrierId;
    private String carrierAccountId;
    private RateCarrierService carrierService;
    private Boolean cheapest;
    private Boolean fastest;
    private Boolean customerPreference;
    private Boolean carrierDegraded;

    public String getId() {
        return id;
    }

    public Rate setId(String id) {
        this.id = id;
        return this;
    }

    public String getCarrierId() {
        return carrierId;
    }

    public Rate setCarrierId(String carrierId) {
        this.carrierId = carrierId;
        return this;
    }

    /** Pass to ShipmentCreateRequest. */
    public String getCarrierAccountId() {
        return carrierAccountId;
    }

    public Rate setCarrierAccountId(String carrierAccountId) {
        this.carrierAccountId = carrierAccountId;
        return this;
    }

    public RateCarrierService getCarrierService() {
        return carrierService;
    }

    public Rate setCarrierService(RateCarrierService carrierService) {
        this.carrierService = carrierService;
        return this;
    }

    public Boolean getCheapest() {
        return cheapest;
    }

    public Rate setCheapest(Boolean cheapest) {
        this.cheapest = cheapest;
        return this;
    }

    public Boolean getFastest() {
        return fastest;
    }

    public Rate setFastest(Boolean fastest) {
        this.fastest = fastest;
        return this;
    }

    /** The option the buyer chose at checkout. */
    public Boolean getCustomerPreference() {
        return customerPreference;
    }

    public Rate setCustomerPreference(Boolean customerPreference) {
        this.customerPreference = customerPreference;
        return this;
    }

    /** Label creation at this carrier is failing. */
    public Boolean getCarrierDegraded() {
        return carrierDegraded;
    }

    public Rate setCarrierDegraded(Boolean carrierDegraded) {
        this.carrierDegraded = carrierDegraded;
        return this;
    }

    /** False when the price is 0, which means "no price for this route", not free. */
    public boolean hasPrice() {
        return carrierService != null && carrierService.getPrice() != null && carrierService.getPrice() > 0;
    }

    /** True for a Shipink agreement, which needs a card id on the shipment. */
    public boolean requiresCard() {
        return carrierService != null && Provider.SHIPINK.equals(carrierService.getProvider());
    }
}
