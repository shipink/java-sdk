package io.shipink;

import io.shipink.model.Warehouse;
import io.shipink.model.WarehouseRequest;

/** Warehouses: the addresses you ship from. */
public final class Warehouses {
    private final Transport transport;

    Warehouses(Transport transport) {
        this.transport = transport;
    }

    /** The first 10 warehouses. */
    public Page<Warehouse> list() {
        return list(1, 10);
    }

    /** One page of warehouses. Pages start at 1; limit is at most 100. */
    public Page<Warehouse> list(int page, int limit) {
        return transport.page("/warehouses", page, limit, null, Warehouse.class);
    }

    /** Every warehouse; the pages are fetched as you iterate. */
    public Iterable<Warehouse> all() {
        return transport.all("/warehouses", null, Warehouse.class);
    }

    public Warehouse get(String warehouseId) {
        return transport.one("GET", Transport.id("/warehouses", warehouseId), null, Warehouse.class, null, null);
    }

    public Warehouse create(WarehouseRequest request) {
        return transport.one("POST", "/warehouses", request, Warehouse.class, null, null);
    }

    public Warehouse update(String warehouseId, WarehouseRequest request) {
        return transport.one("PUT", Transport.id("/warehouses", warehouseId), request, Warehouse.class, null, null);
    }

    public void delete(String warehouseId) {
        transport.delete(Transport.id("/warehouses", warehouseId));
    }
}
