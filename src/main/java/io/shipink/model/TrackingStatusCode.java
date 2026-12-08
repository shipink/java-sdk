package io.shipink.model;

/** Tracking status codes. */
public final class TrackingStatusCode {
    /** Created, not yet handed to the carrier. */
    public static final String PENDING = "pending";

    /** Handed to the carrier. */
    public static final String IN_TRANSIT = "in-transit";

    /** Out for delivery. */
    public static final String IN_DELIVERY = "in-delivery";

    /** An attempt failed or it waits at a branch; delivery continues. */
    public static final String DELAYED = "delayed";

    public static final String DELIVERED = "delivered";

    /** Lost or cannot be delivered to either party (final). */
    public static final String UNDELIVERED = "undelivered";

    public static final String RETURNED = "returned";

    public static final String CANCELED = "canceled";

    /** Carrier status not yet mapped. */
    public static final String UNKNOWN = "unknown";

    private TrackingStatusCode() {}
}
