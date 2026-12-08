package io.shipink.model;

/** Delivery terms for international shipments. */
public final class Incoterm {
    /** The sender pays duties and taxes. */
    public static final String DDP = "DDP";

    /** The recipient pays duties and taxes. */
    public static final String DAP = "DAP";

    private Incoterm() {}
}
