package io.shipink;

/** One field error of an API error. */
public final class ErrorDetail {
    private final String field;
    private final String error;

    public ErrorDetail(String field, String error) {
        this.field = field;
        this.error = error;
    }

    /** The field that failed, or "carrier_error" for a message that comes from the carrier. */
    public String getField() {
        return field;
    }

    public String getError() {
        return error;
    }

    @Override
    public String toString() {
        return field + ": " + error;
    }
}
