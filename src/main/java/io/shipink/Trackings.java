package io.shipink;

import io.shipink.model.Tracking;

/** Delivery status. */
public final class Trackings {
    private final Transport transport;

    Trackings(Transport transport) {
        this.transport = transport;
    }

    /** The tracking for a tracking number ({@code shipment.getTracking().getId()}). */
    public Tracking get(String trackingNumber) {
        return transport.one("GET", Transport.id("/trackings", trackingNumber), null, Tracking.class, null, null);
    }
}
