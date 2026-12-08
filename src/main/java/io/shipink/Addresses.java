package io.shipink;

import io.shipink.model.AddressBookEntry;
import io.shipink.model.AddressBookRequest;
import java.util.Map;

/** The address book: saved customer and recipient addresses. */
public final class Addresses {
    private final Transport transport;

    Addresses(Transport transport) {
        this.transport = transport;
    }

    /** The first 10 entries. */
    public Page<AddressBookEntry> list() {
        return list(null, 1, 10);
    }

    /** One page of the address book. Pages start at 1; limit is at most 100. */
    public Page<AddressBookEntry> list(int page, int limit) {
        return list(null, page, limit);
    }

    /** One page of the entries that match the filter (which may be null). */
    public Page<AddressBookEntry> list(AddressFilter filter, int page, int limit) {
        return transport.page("/addresses", page, limit, query(filter), AddressBookEntry.class);
    }

    /** Every entry; the pages are fetched as you iterate. */
    public Iterable<AddressBookEntry> all() {
        return all(null);
    }

    /** Every entry that matches the filter (which may be null). */
    public Iterable<AddressBookEntry> all(AddressFilter filter) {
        return transport.all("/addresses", query(filter), AddressBookEntry.class);
    }

    public AddressBookEntry get(String addressId) {
        return transport.one("GET", Transport.id("/addresses", addressId), null, AddressBookEntry.class, null, null);
    }

    public AddressBookEntry create(AddressBookRequest request) {
        return transport.one("POST", "/addresses", request, AddressBookEntry.class, null, null);
    }

    /** Changes only the fields you set. */
    public AddressBookEntry update(String addressId, AddressBookRequest request) {
        return transport.one(
                "PUT", Transport.id("/addresses", addressId), request, AddressBookEntry.class, null, null);
    }

    public void delete(String addressId) {
        transport.delete(Transport.id("/addresses", addressId));
    }

    private static Map<String, String> query(AddressFilter filter) {
        return filter == null ? null : filter.toQuery();
    }
}
