package io.shipink.model;

import com.fasterxml.jackson.databind.JsonNode;
import java.time.Instant;
import java.util.List;

public class Order {
    private String id;
    private String userId;
    private String status;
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
    private List<JsonNode> shipments;
    private List<JsonNode> activities;
    private Instant createdAt;
    private Instant updatedAt;
    private Instant deletedAt;

    public String getId() {
        return id;
    }

    public Order setId(String id) {
        this.id = id;
        return this;
    }

    public String getUserId() {
        return userId;
    }

    public Order setUserId(String userId) {
        this.userId = userId;
        return this;
    }

    public String getStatus() {
        return status;
    }

    public Order setStatus(String status) {
        this.status = status;
        return this;
    }

    public SalesChannel getSalesChannel() {
        return salesChannel;
    }

    public Order setSalesChannel(SalesChannel salesChannel) {
        this.salesChannel = salesChannel;
        return this;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Order setCustomer(Customer customer) {
        this.customer = customer;
        return this;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public Order setItems(List<OrderItem> items) {
        this.items = items;
        return this;
    }

    public String getNote() {
        return note;
    }

    public Order setNote(String note) {
        this.note = note;
        return this;
    }

    public String getLanguage() {
        return language;
    }

    public Order setLanguage(String language) {
        this.language = language;
        return this;
    }

    public String getCurrency() {
        return currency;
    }

    public Order setCurrency(String currency) {
        this.currency = currency;
        return this;
    }

    public Double getPrice() {
        return price;
    }

    public Order setPrice(Double price) {
        this.price = price;
        return this;
    }

    public OrderPayment getPayment() {
        return payment;
    }

    public Order setPayment(OrderPayment payment) {
        this.payment = payment;
        return this;
    }

    public OrderBilling getBilling() {
        return billing;
    }

    public Order setBilling(OrderBilling billing) {
        this.billing = billing;
        return this;
    }

    public Instant getPlacedAt() {
        return placedAt;
    }

    public Order setPlacedAt(Instant placedAt) {
        this.placedAt = placedAt;
        return this;
    }

    /** Raw JSON: the docs leave the shape open. */
    public List<JsonNode> getShipments() {
        return shipments;
    }

    public Order setShipments(List<JsonNode> shipments) {
        this.shipments = shipments;
        return this;
    }

    /** Raw JSON: the docs leave the shape open. */
    public List<JsonNode> getActivities() {
        return activities;
    }

    public Order setActivities(List<JsonNode> activities) {
        this.activities = activities;
        return this;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Order setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public Order setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public Instant getDeletedAt() {
        return deletedAt;
    }

    public Order setDeletedAt(Instant deletedAt) {
        this.deletedAt = deletedAt;
        return this;
    }
}
