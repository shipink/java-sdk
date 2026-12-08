package io.shipink.model;

import java.time.Instant;

public class ShipmentTracking {
    private String id;
    private String url;
    private Instant estimatedDeliveryAt;
    private Instant updatedAt;
    private String status;

    /** Pass to trackings().get. */
    public String getId() {
        return id;
    }

    public ShipmentTracking setId(String id) {
        this.id = id;
        return this;
    }

    public String getUrl() {
        return url;
    }

    public ShipmentTracking setUrl(String url) {
        this.url = url;
        return this;
    }

    public Instant getEstimatedDeliveryAt() {
        return estimatedDeliveryAt;
    }

    public ShipmentTracking setEstimatedDeliveryAt(Instant estimatedDeliveryAt) {
        this.estimatedDeliveryAt = estimatedDeliveryAt;
        return this;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public ShipmentTracking setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    /** See TrackingStatusCode. */
    public String getStatus() {
        return status;
    }

    public ShipmentTracking setStatus(String status) {
        this.status = status;
        return this;
    }
}
