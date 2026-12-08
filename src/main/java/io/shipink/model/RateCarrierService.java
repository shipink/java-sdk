package io.shipink.model;

public class RateCarrierService {
    private String id;
    private String name;
    private Double price;
    private String currency;
    private Integer deliveryTime;
    private String provider;
    private Boolean isMarketplace;
    private Double priceTry;
    private Double charge;
    private Double chargeTry;

    /** Pass to ShipmentCreateRequest.setCarrierServiceId. */
    public String getId() {
        return id;
    }

    public RateCarrierService setId(String id) {
        this.id = id;
        return this;
    }

    public String getName() {
        return name;
    }

    public RateCarrierService setName(String name) {
        this.name = name;
        return this;
    }

    /** Excluding VAT; 0 means no price for this route. */
    public Double getPrice() {
        return price;
    }

    public RateCarrierService setPrice(Double price) {
        this.price = price;
        return this;
    }

    public String getCurrency() {
        return currency;
    }

    public RateCarrierService setCurrency(String currency) {
        this.currency = currency;
        return this;
    }

    /** Hours. */
    public Integer getDeliveryTime() {
        return deliveryTime;
    }

    public RateCarrierService setDeliveryTime(Integer deliveryTime) {
        this.deliveryTime = deliveryTime;
        return this;
    }

    /** See Provider. */
    public String getProvider() {
        return provider;
    }

    public RateCarrierService setProvider(String provider) {
        this.provider = provider;
        return this;
    }

    public Boolean isMarketplace() {
        return isMarketplace;
    }

    public RateCarrierService setIsMarketplace(Boolean isMarketplace) {
        this.isMarketplace = isMarketplace;
        return this;
    }

    /** Price in TRY, for USD/EUR-priced Shipink agreements. */
    public Double getPriceTry() {
        return priceTry;
    }

    public RateCarrierService setPriceTry(Double priceTry) {
        this.priceTry = priceTry;
        return this;
    }

    /** Debited from your Shipink balance; Shipink agreements only. */
    public Double getCharge() {
        return charge;
    }

    public RateCarrierService setCharge(Double charge) {
        this.charge = charge;
        return this;
    }

    /** Charge in TRY, for USD/EUR-priced Shipink agreements. */
    public Double getChargeTry() {
        return chargeTry;
    }

    public RateCarrierService setChargeTry(Double chargeTry) {
        this.chargeTry = chargeTry;
        return this;
    }
}
