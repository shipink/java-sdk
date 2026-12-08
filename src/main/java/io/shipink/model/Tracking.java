package io.shipink.model;

import java.time.Instant;
import java.util.List;

public class Tracking {
    private String id;
    private String shipmentId;
    private String orderId;
    private String direction;
    private TrackingCarrier carrier;
    private TrackingStatus status;
    private List<TrackingStatus> history;
    private String deliveryPlannedDate;
    private Instant createdAt;
    private Instant updatedAt;

    public String getId() {
        return id;
    }

    public Tracking setId(String id) {
        this.id = id;
        return this;
    }

    public String getShipmentId() {
        return shipmentId;
    }

    public Tracking setShipmentId(String shipmentId) {
        this.shipmentId = shipmentId;
        return this;
    }

    public String getOrderId() {
        return orderId;
    }

    public Tracking setOrderId(String orderId) {
        this.orderId = orderId;
        return this;
    }

    public String getDirection() {
        return direction;
    }

    public Tracking setDirection(String direction) {
        this.direction = direction;
        return this;
    }

    public TrackingCarrier getCarrier() {
        return carrier;
    }

    public Tracking setCarrier(TrackingCarrier carrier) {
        this.carrier = carrier;
        return this;
    }

    /** Current status. */
    public TrackingStatus getStatus() {
        return status;
    }

    public Tracking setStatus(TrackingStatus status) {
        this.status = status;
        return this;
    }

    /** Every status so far. */
    public List<TrackingStatus> getHistory() {
        return history;
    }

    public Tracking setHistory(List<TrackingStatus> history) {
        this.history = history;
        return this;
    }

    public String getDeliveryPlannedDate() {
        return deliveryPlannedDate;
    }

    public Tracking setDeliveryPlannedDate(String deliveryPlannedDate) {
        this.deliveryPlannedDate = deliveryPlannedDate;
        return this;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Tracking setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public Tracking setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }
}
