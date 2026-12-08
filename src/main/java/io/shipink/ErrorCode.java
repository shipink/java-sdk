package io.shipink;

/** The error codes the API documents ({@link ShipinkApiException#getCode()}). */
public final class ErrorCode {
    public static final String INVALID_INPUT = "INVALID_INPUT";

    public static final String NOT_FOUND = "NOT_FOUND";

    /** One of your own carrier accounts has wrong credentials; the message names the carrier. */
    public static final String CREDENTIALS_INVALID = "CREDENTIALS_INVALID";

    /** The carrier is unreachable. No shipment was created and any charge was reverted. */
    public static final String CARRIER_UNAVAILABLE = "CARRIER_UNAVAILABLE";

    /** The carrier did not answer in time. No shipment was created and any charge was reverted. */
    public static final String SHIPMENT_CARRIER_REQUEST_TIMEOUT = "SHIPMENT_CARRIER_REQUEST_TIMEOUT";

    private ErrorCode() {}
}
