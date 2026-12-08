package io.shipink;

import io.shipink.model.Order;
import io.shipink.model.OrderCreateRequest;
import io.shipink.model.OrderUpdateRequest;

/** Orders. An order must exist before a shipment can be created for it. */
public final class Orders {
    private final Transport transport;

    Orders(Transport transport) {
        this.transport = transport;
    }

    /** The first 10 orders. */
    public Page<Order> list() {
        return list(1, 10);
    }

    /** One page of orders. Pages start at 1; limit is at most 100. */
    public Page<Order> list(int page, int limit) {
        return transport.page("/orders", page, limit, null, Order.class);
    }

    /** Every order; the pages are fetched as you iterate. */
    public Iterable<Order> all() {
        return transport.all("/orders", null, Order.class);
    }

    public Order get(String orderId) {
        return transport.one("GET", Transport.id("/orders", orderId), null, Order.class, null, null);
    }

    public Order create(OrderCreateRequest request) {
        return transport.one("POST", "/orders", request, Order.class, null, null);
    }

    public Order update(String orderId, OrderUpdateRequest request) {
        return transport.one("PUT", Transport.id("/orders", orderId), request, Order.class, null, null);
    }

    public void delete(String orderId) {
        transport.delete(Transport.id("/orders", orderId));
    }
}
