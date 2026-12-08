package io.shipink.model;

/** Values of a rate's or carrier account's provider. */
public final class Provider {
    /** Shipink's agreement: charged to your balance or card. */
    public static final String SHIPINK = "shipink";

    /** Your own contract with the carrier. */
    public static final String USER = "user";

    private Provider() {}
}
