package io.shipink;

import io.shipink.model.Carrier;
import java.util.List;

/** The carriers available in Shipink. */
public final class Carriers {
    private final Transport transport;

    Carriers(Transport transport) {
        this.transport = transport;
    }

    public List<Carrier> list() {
        return transport.list("GET", "/carriers", null, Carrier.class);
    }
}
