package io.shipink.model;

public class TrackingCarrier {
    private String shipmentId;
    private String trackingUrl;

    public String getShipmentId() {
        return shipmentId;
    }

    public TrackingCarrier setShipmentId(String shipmentId) {
        this.shipmentId = shipmentId;
        return this;
    }

    public String getTrackingUrl() {
        return trackingUrl;
    }

    public TrackingCarrier setTrackingUrl(String trackingUrl) {
        this.trackingUrl = trackingUrl;
        return this;
    }
}
