package io.shipink;

/** The base of everything this SDK throws. */
public class ShipinkException extends RuntimeException {
    public ShipinkException(String message) {
        super(message);
    }

    public ShipinkException(String message, Throwable cause) {
        super(message, cause);
    }
}
