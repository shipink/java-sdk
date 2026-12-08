package io.shipink.model;

import java.time.Instant;
import java.util.List;

/** The body of POST /orders. Customer, items, currency and price are required. */
public class OrderCreateRequest {
    private SalesChannel salesChannel;
    private Customer customer;
    private List<OrderItem> items;
    private String note;
    private String language;
    private String currency;
    private Double price;
    private OrderPayment payment;
    private OrderBilling billing;
    private Instant placedAt;

    public SalesChannel getSalesChannel() {
        return salesChannel;
    }

    public OrderCreateRequest setSalesChannel(SalesChannel salesChannel) {
        this.salesChannel = salesChannel;
        return this;
    }

    public Customer getCustomer() {
        return customer;
    }

    public OrderCreateRequest setCustomer(Customer customer) {
        this.customer = customer;
        return this;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public OrderCreateRequest setItems(List<OrderItem> items) {
        this.items = items;
        return this;
    }

    public String getNote() {
        return note;
    }

    public OrderCreateRequest setNote(String note) {
        this.note = note;
        return this;
    }

    public String getLanguage() {
        return language;
    }

    public OrderCreateRequest setLanguage(String language) {
        this.language = language;
        return this;
    }

    /** E.g. TRY. */
    public String getCurrency() {
        return currency;
    }

    public OrderCreateRequest setCurrency(String currency) {
        this.currency = currency;
        return this;
    }

    public Double getPrice() {
        return price;
    }

    public OrderCreateRequest setPrice(Double price) {
        this.price = price;
        return this;
    }

    public OrderPayment getPayment() {
        return payment;
    }

    public OrderCreateRequest setPayment(OrderPayment payment) {
        this.payment = payment;
        return this;
    }

    public OrderBilling getBilling() {
        return billing;
    }

    public OrderCreateRequest setBilling(OrderBilling billing) {
        this.billing = billing;
        return this;
    }

    public Instant getPlacedAt() {
        return placedAt;
    }

    public OrderCreateRequest setPlacedAt(Instant placedAt) {
        this.placedAt = placedAt;
        return this;
    }
}
