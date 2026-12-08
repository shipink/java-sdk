package io.shipink;

import java.util.LinkedHashMap;
import java.util.Map;

/** Narrows an address book list. Fields left null are not filtered on. */
public final class AddressFilter {
    private String name;
    private String phone;
    private String email;

    public AddressFilter name(String name) {
        this.name = name;
        return this;
    }

    /** The main phone number. */
    public AddressFilter phone(String phone) {
        this.phone = phone;
        return this;
    }

    /** The main e-mail address. */
    public AddressFilter email(String email) {
        this.email = email;
        return this;
    }

    Map<String, String> toQuery() {
        Map<String, String> query = new LinkedHashMap<>();
        query.put("name", name);
        query.put("phone", phone);
        query.put("email", email);
        return query;
    }
}
