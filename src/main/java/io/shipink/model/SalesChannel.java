package io.shipink.model;

import java.time.Instant;

public class SalesChannel {
    private String id;
    private String accountId;
    private String orderId;
    private String orderNumber;
    private String deliveryOption;
    private String name;
    private String url;
    private String logo;
    private Boolean markAsPaid;
    private String brandColor;
    private Instant updatedAt;
    private Boolean useCarrierTrackingPage;
    private Boolean useCarrierShipmentId;
    private Boolean useCarrierShipmentIdLocked;
    private Boolean isMarketplace;

    /** E.g. shopify. */
    public String getId() {
        return id;
    }

    public SalesChannel setId(String id) {
        this.id = id;
        return this;
    }

    /** Your sales channel account. */
    public String getAccountId() {
        return accountId;
    }

    public SalesChannel setAccountId(String accountId) {
        this.accountId = accountId;
        return this;
    }

    public String getOrderId() {
        return orderId;
    }

    public SalesChannel setOrderId(String orderId) {
        this.orderId = orderId;
        return this;
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public SalesChannel setOrderNumber(String orderNumber) {
        this.orderNumber = orderNumber;
        return this;
    }

    public String getDeliveryOption() {
        return deliveryOption;
    }

    public SalesChannel setDeliveryOption(String deliveryOption) {
        this.deliveryOption = deliveryOption;
        return this;
    }

    public String getName() {
        return name;
    }

    public SalesChannel setName(String name) {
        this.name = name;
        return this;
    }

    public String getUrl() {
        return url;
    }

    public SalesChannel setUrl(String url) {
        this.url = url;
        return this;
    }

    public String getLogo() {
        return logo;
    }

    public SalesChannel setLogo(String logo) {
        this.logo = logo;
        return this;
    }

    public Boolean getMarkAsPaid() {
        return markAsPaid;
    }

    public SalesChannel setMarkAsPaid(Boolean markAsPaid) {
        this.markAsPaid = markAsPaid;
        return this;
    }

    public String getBrandColor() {
        return brandColor;
    }

    public SalesChannel setBrandColor(String brandColor) {
        this.brandColor = brandColor;
        return this;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public SalesChannel setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public Boolean getUseCarrierTrackingPage() {
        return useCarrierTrackingPage;
    }

    public SalesChannel setUseCarrierTrackingPage(Boolean useCarrierTrackingPage) {
        this.useCarrierTrackingPage = useCarrierTrackingPage;
        return this;
    }

    public Boolean getUseCarrierShipmentId() {
        return useCarrierShipmentId;
    }

    public SalesChannel setUseCarrierShipmentId(Boolean useCarrierShipmentId) {
        this.useCarrierShipmentId = useCarrierShipmentId;
        return this;
    }

    public Boolean getUseCarrierShipmentIdLocked() {
        return useCarrierShipmentIdLocked;
    }

    public SalesChannel setUseCarrierShipmentIdLocked(Boolean useCarrierShipmentIdLocked) {
        this.useCarrierShipmentIdLocked = useCarrierShipmentIdLocked;
        return this;
    }

    public Boolean isMarketplace() {
        return isMarketplace;
    }

    public SalesChannel setIsMarketplace(Boolean isMarketplace) {
        this.isMarketplace = isMarketplace;
        return this;
    }
}
