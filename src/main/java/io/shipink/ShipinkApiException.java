package io.shipink;

import java.util.Collections;
import java.util.List;

/** An error answer from the API. */
public class ShipinkApiException extends ShipinkException {
    private final int status;
    private final String code;
    private final List<ErrorDetail> details;
    private final String body;

    public ShipinkApiException(int status, String code, String message, List<ErrorDetail> details, String body) {
        super(message);
        this.status = status;
        this.code = code;
        this.details = details == null ? Collections.emptyList() : Collections.unmodifiableList(details);
        this.body = body;
    }

    /** The HTTP status. */
    public int getStatus() {
        return status;
    }

    /**
     * Stable and machine-readable (see {@link ErrorCode}). Branch on it, not on the message, which is
     * localized. Null when the answer carried none.
     */
    public String getCode() {
        return code;
    }

    /** The field errors. Never null. */
    public List<ErrorDetail> getDetails() {
        return details;
    }

    /** The start of the raw answer, for diagnostics. May be null. */
    public String getBody() {
        return body;
    }

    /** True when the API says nothing happened and the same request can be sent again. */
    public boolean isRetryable() {
        return ErrorCode.CARRIER_UNAVAILABLE.equals(code) || ErrorCode.SHIPMENT_CARRIER_REQUEST_TIMEOUT.equals(code);
    }

    /** The carrier's own message when the error came from the carrier, else null. Worth showing to the user. */
    public String getCarrierError() {
        for (ErrorDetail detail : details) {
            if ("carrier_error".equals(detail.getField())) {
                return detail.getError();
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return getClass().getName() + ": " + getMessage() + " (HTTP " + status + (code == null ? "" : ", " + code) + ")";
    }
}
