package io.shipink.model;

import java.time.Instant;
import java.util.List;

public class Shipment {
    private String id;
    private String userId;
    private String orderId;
    private ShipmentCarrier carrier;
    private String content;
    private String language;
    private String note;
    private List<Package> packages;
    private ShipmentParty sender;
    private ShipmentParty recipient;
    private List<ShipmentItem> items;
    private ShipmentPayment payment;
    private ShipmentCustoms customs;
    private ShipmentExtras extras;
    private ShipmentDocument document;
    private ShipmentTracking tracking;
    private ShipmentRate rate;
    private String direction;
    private String source;
    private Boolean async;
    private Boolean createInvoice;
    private Instant shippedAt;
    private Instant deliveredAt;
    private Instant createdAt;
    private Instant updatedAt;
    private Instant deletedAt;

    public String getId() {
        return id;
    }

    public Shipment setId(String id) {
        this.id = id;
        return this;
    }

    public String getUserId() {
        return userId;
    }

    public Shipment setUserId(String userId) {
        this.userId = userId;
        return this;
    }

    public String getOrderId() {
        return orderId;
    }

    public Shipment setOrderId(String orderId) {
        this.orderId = orderId;
        return this;
    }

    public ShipmentCarrier getCarrier() {
        return carrier;
    }

    public Shipment setCarrier(ShipmentCarrier carrier) {
        this.carrier = carrier;
        return this;
    }

    public String getContent() {
        return content;
    }

    public Shipment setContent(String content) {
        this.content = content;
        return this;
    }

    public String getLanguage() {
        return language;
    }

    public Shipment setLanguage(String language) {
        this.language = language;
        return this;
    }

    public String getNote() {
        return note;
    }

    public Shipment setNote(String note) {
        this.note = note;
        return this;
    }

    public List<Package> getPackages() {
        return packages;
    }

    public Shipment setPackages(List<Package> packages) {
        this.packages = packages;
        return this;
    }

    public ShipmentParty getSender() {
        return sender;
    }

    public Shipment setSender(ShipmentParty sender) {
        this.sender = sender;
        return this;
    }

    public ShipmentParty getRecipient() {
        return recipient;
    }

    public Shipment setRecipient(ShipmentParty recipient) {
        this.recipient = recipient;
        return this;
    }

    public List<ShipmentItem> getItems() {
        return items;
    }

    public Shipment setItems(List<ShipmentItem> items) {
        this.items = items;
        return this;
    }

    public ShipmentPayment getPayment() {
        return payment;
    }

    public Shipment setPayment(ShipmentPayment payment) {
        this.payment = payment;
        return this;
    }

    public ShipmentCustoms getCustoms() {
        return customs;
    }

    public Shipment setCustoms(ShipmentCustoms customs) {
        this.customs = customs;
        return this;
    }

    public ShipmentExtras getExtras() {
        return extras;
    }

    public Shipment setExtras(ShipmentExtras extras) {
        this.extras = extras;
        return this;
    }

    public ShipmentDocument getDocument() {
        return document;
    }

    public Shipment setDocument(ShipmentDocument document) {
        this.document = document;
        return this;
    }

    public ShipmentTracking getTracking() {
        return tracking;
    }

    public Shipment setTracking(ShipmentTracking tracking) {
        this.tracking = tracking;
        return this;
    }

    public ShipmentRate getRate() {
        return rate;
    }

    public Shipment setRate(ShipmentRate rate) {
        this.rate = rate;
        return this;
    }

    public String getDirection() {
        return direction;
    }

    public Shipment setDirection(String direction) {
        this.direction = direction;
        return this;
    }

    public String getSource() {
        return source;
    }

    public Shipment setSource(String source) {
        this.source = source;
        return this;
    }

    public Boolean getAsync() {
        return async;
    }

    public Shipment setAsync(Boolean async) {
        this.async = async;
        return this;
    }

    public Boolean getCreateInvoice() {
        return createInvoice;
    }

    public Shipment setCreateInvoice(Boolean createInvoice) {
        this.createInvoice = createInvoice;
        return this;
    }

    public Instant getShippedAt() {
        return shippedAt;
    }

    public Shipment setShippedAt(Instant shippedAt) {
        this.shippedAt = shippedAt;
        return this;
    }

    public Instant getDeliveredAt() {
        return deliveredAt;
    }

    public Shipment setDeliveredAt(Instant deliveredAt) {
        this.deliveredAt = deliveredAt;
        return this;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Shipment setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public Shipment setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public Instant getDeletedAt() {
        return deletedAt;
    }

    public Shipment setDeletedAt(Instant deletedAt) {
        this.deletedAt = deletedAt;
        return this;
    }
}
