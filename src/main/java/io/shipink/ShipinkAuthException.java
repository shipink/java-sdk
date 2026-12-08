package io.shipink;

/** Signing in failed: wrong username or password, or the account cannot sign in. */
public class ShipinkAuthException extends ShipinkApiException {
    public ShipinkAuthException(int status, String code, String message, String body) {
        super(status, code, message, null, body);
    }
}
