package io.shipink.model;

import java.util.List;

/** The body of PUT /orders/{id}. Fields left null are not sent. */
public class OrderUpdateRequest {
    private Customer customer;
    private List<OrderItem> items;
    private String note;
    private String currency;
    private Double price;

    public Customer getCustomer() {
        return customer;
    }

    public OrderUpdateRequest setCustomer(Customer customer) {
        this.customer = customer;
        return this;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public OrderUpdateRequest setItems(List<OrderItem> items) {
        this.items = items;
        return this;
    }

    public String getNote() {
        return note;
    }

    public OrderUpdateRequest setNote(String note) {
        this.note = note;
        return this;
    }

    public String getCurrency() {
        return currency;
    }

    public OrderUpdateRequest setCurrency(String currency) {
        this.currency = currency;
        return this;
    }

    public Double getPrice() {
        return price;
    }

    public OrderUpdateRequest setPrice(Double price) {
        this.price = price;
        return this;
    }
}
