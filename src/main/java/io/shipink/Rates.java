package io.shipink;

import io.shipink.model.Rate;
import io.shipink.model.RateRequest;
import java.util.List;

/** Shipping prices. */
public final class Rates {
    private final Transport transport;

    Rates(Transport transport) {
        this.transport = transport;
    }

    /**
     * Prices from the carriers available for these packages and this recipient. Prices exclude VAT, and a
     * price of 0 means "no price for this route" ({@link Rate#hasPrice()}).
     */
    public List<Rate> calculate(RateRequest request) {
        return transport.list("POST", "/rates", request, Rate.class);
    }
}
