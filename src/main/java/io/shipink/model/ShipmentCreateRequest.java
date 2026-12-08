package io.shipink.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;

/** The body of POST /shipments. Order id, carrier service id, carrier account id, warehouse id and packages are required. */
public class ShipmentCreateRequest {
    private String orderId;
    private String carrierServiceId;
    private String carrierAccountId;
    private String warehouseId;
    private String direction;
    private String cardId;
    private List<Package> packages;
    private ShipmentPayment payment;
    private String incoterm;
    private SalesInvoice salesInvoice;
    private Boolean createInvoice;
    private ShipmentExtras extras;
    @JsonIgnore
    private String labelLanguage;

    public String getOrderId() {
        return orderId;
    }

    public ShipmentCreateRequest setOrderId(String orderId) {
        this.orderId = orderId;
        return this;
    }

    /** Carrier service id of the chosen rate. */
    public String getCarrierServiceId() {
        return carrierServiceId;
    }

    public ShipmentCreateRequest setCarrierServiceId(String carrierServiceId) {
        this.carrierServiceId = carrierServiceId;
        return this;
    }

    /** Carrier account id of the chosen rate. */
    public String getCarrierAccountId() {
        return carrierAccountId;
    }

    public ShipmentCreateRequest setCarrierAccountId(String carrierAccountId) {
        this.carrierAccountId = carrierAccountId;
        return this;
    }

    public String getWarehouseId() {
        return warehouseId;
    }

    public ShipmentCreateRequest setWarehouseId(String warehouseId) {
        this.warehouseId = warehouseId;
        return this;
    }

    /** Outgoing when null; see Direction. */
    public String getDirection() {
        return direction;
    }

    public ShipmentCreateRequest setDirection(String direction) {
        this.direction = direction;
        return this;
    }

    /** Required on Shipink agreements. */
    public String getCardId() {
        return cardId;
    }

    public ShipmentCreateRequest setCardId(String cardId) {
        this.cardId = cardId;
        return this;
    }

    public List<Package> getPackages() {
        return packages;
    }

    public ShipmentCreateRequest setPackages(List<Package> packages) {
        this.packages = packages;
        return this;
    }

    /** Set for cash on delivery. */
    public ShipmentPayment getPayment() {
        return payment;
    }

    public ShipmentCreateRequest setPayment(ShipmentPayment payment) {
        this.payment = payment;
        return this;
    }

    /** International shipments only; see Incoterm. */
    public String getIncoterm() {
        return incoterm;
    }

    public ShipmentCreateRequest setIncoterm(String incoterm) {
        this.incoterm = incoterm;
        return this;
    }

    public SalesInvoice getSalesInvoice() {
        return salesInvoice;
    }

    public ShipmentCreateRequest setSalesInvoice(SalesInvoice salesInvoice) {
        this.salesInvoice = salesInvoice;
        return this;
    }

    public Boolean getCreateInvoice() {
        return createInvoice;
    }

    public ShipmentCreateRequest setCreateInvoice(Boolean createInvoice) {
        this.createInvoice = createInvoice;
        return this;
    }

    public ShipmentExtras getExtras() {
        return extras;
    }

    public ShipmentCreateRequest setExtras(ShipmentExtras extras) {
        this.extras = extras;
        return this;
    }

    /** Language of the label, "tr" or "en"; sent as the X-Language header, not in the body. */
    public String getLabelLanguage() {
        return labelLanguage;
    }

    public ShipmentCreateRequest setLabelLanguage(String labelLanguage) {
        this.labelLanguage = labelLanguage;
        return this;
    }
}
