package io.shipink;

import io.shipink.model.Card;

/** Payment cards. A card id is needed to create shipments on Shipink agreements. */
public final class Cards {
    private final Transport transport;

    Cards(Transport transport) {
        this.transport = transport;
    }

    /** The first 10 cards. */
    public Page<Card> list() {
        return list(1, 10);
    }

    /** One page of cards. Pages start at 1; limit is at most 100. */
    public Page<Card> list(int page, int limit) {
        return transport.page("/cards", page, limit, null, Card.class);
    }

    /** Every card; the pages are fetched as you iterate. */
    public Iterable<Card> all() {
        return transport.all("/cards", null, Card.class);
    }
}
