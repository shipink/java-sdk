package io.shipink;

import io.shipink.model.CarrierAccount;

/** The carrier accounts linked to your Shipink account. */
public final class CarrierAccounts {
    private final Transport transport;

    CarrierAccounts(Transport transport) {
        this.transport = transport;
    }

    /** The first 10 carrier accounts. */
    public Page<CarrierAccount> list() {
        return list(1, 10);
    }

    /** One page of carrier accounts. Pages start at 1; limit is at most 100. */
    public Page<CarrierAccount> list(int page, int limit) {
        return transport.page("/carrier-accounts", page, limit, null, CarrierAccount.class);
    }

    /** Every carrier account; the pages are fetched as you iterate. */
    public Iterable<CarrierAccount> all() {
        return transport.all("/carrier-accounts", null, CarrierAccount.class);
    }
}
