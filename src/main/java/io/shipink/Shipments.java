package io.shipink;

import io.shipink.model.Shipment;
import io.shipink.model.ShipmentCreateRequest;

/** Shipments and their labels. */
public final class Shipments {
    private final Transport transport;

    Shipments(Transport transport) {
        this.transport = transport;
    }

    /** The first 10 shipments. */
    public Page<Shipment> list() {
        return list(1, 10);
    }

    /** One page of shipments. Pages start at 1; limit is at most 100. */
    public Page<Shipment> list(int page, int limit) {
        return transport.page("/shipments", page, limit, null, Shipment.class);
    }

    /** Every shipment; the pages are fetched as you iterate. */
    public Iterable<Shipment> all() {
        return transport.all("/shipments", null, Shipment.class);
    }

    public Shipment get(String shipmentId) {
        return transport.one("GET", Transport.id("/shipments", shipmentId), null, Shipment.class, null, null);
    }

    /**
     * Creates a shipment and its label. It waits for the carrier and can take up to 45 seconds.
     *
     * <p>It is not idempotent. It is repeated automatically only when the API says no shipment was
     * created ({@link ShipinkApiException#isRetryable()}). If it ends in a {@link ShipinkTimeoutException}
     * or a {@link ShipinkConnectionException}, the shipment may exist: look for your order in
     * {@link #list()} before sending it again, or you may buy a second label.
     */
    public Shipment create(ShipmentCreateRequest request) {
        return transport.one(
                "POST", "/shipments", request, Shipment.class, transport.shipmentTimeout, request.getLabelLanguage());
    }

    /**
     * Cancels a shipment. Only pending or cancelled shipments can be deleted; one that was handed to the
     * carrier or delivered answers {@link ErrorCode#INVALID_INPUT}.
     */
    public void delete(String shipmentId) {
        transport.delete(Transport.id("/shipments", shipmentId));
    }
}
