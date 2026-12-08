package io.shipink;

/** The API could not be reached, or the connection broke. The cause is the I/O error. */
public class ShipinkConnectionException extends ShipinkException {
    public ShipinkConnectionException(String message, Throwable cause) {
        super(message, cause);
    }
}
