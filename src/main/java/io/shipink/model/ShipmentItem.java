package io.shipink.model;

public class ShipmentItem {
    private String id;
    private String name;
    private String category;
    private Integer quantity;
    private Double unitPrice;
    private String origin;
    private String hsCode;
    private String sku;
    private Double weight;
    private Dimensions dimensions;

    public String getId() {
        return id;
    }

    public ShipmentItem setId(String id) {
        this.id = id;
        return this;
    }

    public String getName() {
        return name;
    }

    public ShipmentItem setName(String name) {
        this.name = name;
        return this;
    }

    public String getCategory() {
        return category;
    }

    public ShipmentItem setCategory(String category) {
        this.category = category;
        return this;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public ShipmentItem setQuantity(Integer quantity) {
        this.quantity = quantity;
        return this;
    }

    public Double getUnitPrice() {
        return unitPrice;
    }

    public ShipmentItem setUnitPrice(Double unitPrice) {
        this.unitPrice = unitPrice;
        return this;
    }

    public String getOrigin() {
        return origin;
    }

    public ShipmentItem setOrigin(String origin) {
        this.origin = origin;
        return this;
    }

    public String getHsCode() {
        return hsCode;
    }

    public ShipmentItem setHsCode(String hsCode) {
        this.hsCode = hsCode;
        return this;
    }

    public String getSku() {
        return sku;
    }

    public ShipmentItem setSku(String sku) {
        this.sku = sku;
        return this;
    }

    public Double getWeight() {
        return weight;
    }

    public ShipmentItem setWeight(Double weight) {
        this.weight = weight;
        return this;
    }

    public Dimensions getDimensions() {
        return dimensions;
    }

    public ShipmentItem setDimensions(Dimensions dimensions) {
        this.dimensions = dimensions;
        return this;
    }
}
