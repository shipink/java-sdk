package io.shipink.model;

import java.time.Instant;
import java.util.List;

public class CarrierAccount {
    private String id;
    private String userId;
    private String provider;
    private String carrierId;
    private String description;
    private String warehouseId;
    private String status;
    private CarrierAccountSettings settings;
    private List<CarrierAccountService> carrierServices;
    private Instant createdAt;
    private Instant updatedAt;
    private Instant deletedAt;

    public String getId() {
        return id;
    }

    public CarrierAccount setId(String id) {
        this.id = id;
        return this;
    }

    public String getUserId() {
        return userId;
    }

    public CarrierAccount setUserId(String userId) {
        this.userId = userId;
        return this;
    }

    /** See Provider. */
    public String getProvider() {
        return provider;
    }

    public CarrierAccount setProvider(String provider) {
        this.provider = provider;
        return this;
    }

    public String getCarrierId() {
        return carrierId;
    }

    public CarrierAccount setCarrierId(String carrierId) {
        this.carrierId = carrierId;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public CarrierAccount setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getWarehouseId() {
        return warehouseId;
    }

    public CarrierAccount setWarehouseId(String warehouseId) {
        this.warehouseId = warehouseId;
        return this;
    }

    /** Active or passive. */
    public String getStatus() {
        return status;
    }

    public CarrierAccount setStatus(String status) {
        this.status = status;
        return this;
    }

    public CarrierAccountSettings getSettings() {
        return settings;
    }

    public CarrierAccount setSettings(CarrierAccountSettings settings) {
        this.settings = settings;
        return this;
    }

    public List<CarrierAccountService> getCarrierServices() {
        return carrierServices;
    }

    public CarrierAccount setCarrierServices(List<CarrierAccountService> carrierServices) {
        this.carrierServices = carrierServices;
        return this;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public CarrierAccount setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public CarrierAccount setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public Instant getDeletedAt() {
        return deletedAt;
    }

    public CarrierAccount setDeletedAt(Instant deletedAt) {
        this.deletedAt = deletedAt;
        return this;
    }
}
