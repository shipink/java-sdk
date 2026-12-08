package io.shipink.model;

/** The carrier-side identifiers and settings of a shipment. */
public class ShipmentCarrier {
    private String shipmentId;
    private String trackingUrl;
    private String invoiceId;
    private String waybillId;
    private String carrierId;
    private String carrierServiceId;
    private String carrierAccountId;
    private String shipmentType;
    private String language;
    private ShipmentCarrierSettings settings;

    /** The carrier's own number. */
    public String getShipmentId() {
        return shipmentId;
    }

    public ShipmentCarrier setShipmentId(String shipmentId) {
        this.shipmentId = shipmentId;
        return this;
    }

    public String getTrackingUrl() {
        return trackingUrl;
    }

    public ShipmentCarrier setTrackingUrl(String trackingUrl) {
        this.trackingUrl = trackingUrl;
        return this;
    }

    public String getInvoiceId() {
        return invoiceId;
    }

    public ShipmentCarrier setInvoiceId(String invoiceId) {
        this.invoiceId = invoiceId;
        return this;
    }

    public String getWaybillId() {
        return waybillId;
    }

    public ShipmentCarrier setWaybillId(String waybillId) {
        this.waybillId = waybillId;
        return this;
    }

    public String getCarrierId() {
        return carrierId;
    }

    public ShipmentCarrier setCarrierId(String carrierId) {
        this.carrierId = carrierId;
        return this;
    }

    public String getCarrierServiceId() {
        return carrierServiceId;
    }

    public ShipmentCarrier setCarrierServiceId(String carrierServiceId) {
        this.carrierServiceId = carrierServiceId;
        return this;
    }

    public String getCarrierAccountId() {
        return carrierAccountId;
    }

    public ShipmentCarrier setCarrierAccountId(String carrierAccountId) {
        this.carrierAccountId = carrierAccountId;
        return this;
    }

    public String getShipmentType() {
        return shipmentType;
    }

    public ShipmentCarrier setShipmentType(String shipmentType) {
        this.shipmentType = shipmentType;
        return this;
    }

    public String getLanguage() {
        return language;
    }

    public ShipmentCarrier setLanguage(String language) {
        this.language = language;
        return this;
    }

    public ShipmentCarrierSettings getSettings() {
        return settings;
    }

    public ShipmentCarrier setSettings(ShipmentCarrierSettings settings) {
        this.settings = settings;
        return this;
    }
}
