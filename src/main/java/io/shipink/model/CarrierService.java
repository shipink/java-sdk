package io.shipink.model;

public class CarrierService {
    private String id;
    private String carrierId;
    private String name;
    private Integer deliveryTime;
    private String description;
    private Boolean rateEndpointAvailable;
    private CarrierServiceConditions conditions;

    public String getId() {
        return id;
    }

    public CarrierService setId(String id) {
        this.id = id;
        return this;
    }

    public String getCarrierId() {
        return carrierId;
    }

    public CarrierService setCarrierId(String carrierId) {
        this.carrierId = carrierId;
        return this;
    }

    public String getName() {
        return name;
    }

    public CarrierService setName(String name) {
        this.name = name;
        return this;
    }

    /** Hours. */
    public Integer getDeliveryTime() {
        return deliveryTime;
    }

    public CarrierService setDeliveryTime(Integer deliveryTime) {
        this.deliveryTime = deliveryTime;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public CarrierService setDescription(String description) {
        this.description = description;
        return this;
    }

    public Boolean getRateEndpointAvailable() {
        return rateEndpointAvailable;
    }

    public CarrierService setRateEndpointAvailable(Boolean rateEndpointAvailable) {
        this.rateEndpointAvailable = rateEndpointAvailable;
        return this;
    }

    public CarrierServiceConditions getConditions() {
        return conditions;
    }

    public CarrierService setConditions(CarrierServiceConditions conditions) {
        this.conditions = conditions;
        return this;
    }
}
