package io.shipink;

import java.time.Duration;

/**
 * The SDK's time limit ran out. The request is never repeated automatically, because it may have been
 * processed: check before sending it again.
 */
public class ShipinkTimeoutException extends ShipinkException {
    private final Duration timeout;

    public ShipinkTimeoutException(String method, String path, Duration timeout) {
        super("No answer to " + method + " " + path + " within " + timeout.toMillis() / 1000.0
                + " s; the request may still have been processed, check before sending it again.");
        this.timeout = timeout;
    }

    public Duration getTimeout() {
        return timeout;
    }
}
