package io.shipink.model;

public class OrderItem {
    private String id;
    private String salesChannelItemId;
    private String salesChannelProductId;
    private String salesChannelProductVariantId;
    private String externalId;
    private String name;
    private Integer quantity;
    private String category;
    private Double price;
    private Double total;
    private String hsCode;
    private String origin;
    private String sku;
    private String image;
    private Double weight;
    private Dimensions dimensions;
    private String status;
    private Double discount;
    private Double tax;
    private Double taxRate;

    public String getId() {
        return id;
    }

    public OrderItem setId(String id) {
        this.id = id;
        return this;
    }

    public String getSalesChannelItemId() {
        return salesChannelItemId;
    }

    public OrderItem setSalesChannelItemId(String salesChannelItemId) {
        this.salesChannelItemId = salesChannelItemId;
        return this;
    }

    public String getSalesChannelProductId() {
        return salesChannelProductId;
    }

    public OrderItem setSalesChannelProductId(String salesChannelProductId) {
        this.salesChannelProductId = salesChannelProductId;
        return this;
    }

    public String getSalesChannelProductVariantId() {
        return salesChannelProductVariantId;
    }

    public OrderItem setSalesChannelProductVariantId(String salesChannelProductVariantId) {
        this.salesChannelProductVariantId = salesChannelProductVariantId;
        return this;
    }

    public String getExternalId() {
        return externalId;
    }

    public OrderItem setExternalId(String externalId) {
        this.externalId = externalId;
        return this;
    }

    public String getName() {
        return name;
    }

    public OrderItem setName(String name) {
        this.name = name;
        return this;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public OrderItem setQuantity(Integer quantity) {
        this.quantity = quantity;
        return this;
    }

    public String getCategory() {
        return category;
    }

    public OrderItem setCategory(String category) {
        this.category = category;
        return this;
    }

    /** Unit price. */
    public Double getPrice() {
        return price;
    }

    public OrderItem setPrice(Double price) {
        this.price = price;
        return this;
    }

    public Double getTotal() {
        return total;
    }

    public OrderItem setTotal(Double total) {
        this.total = total;
        return this;
    }

    /** Customs tariff number. */
    public String getHsCode() {
        return hsCode;
    }

    public OrderItem setHsCode(String hsCode) {
        this.hsCode = hsCode;
        return this;
    }

    /** Country of origin code. */
    public String getOrigin() {
        return origin;
    }

    public OrderItem setOrigin(String origin) {
        this.origin = origin;
        return this;
    }

    public String getSku() {
        return sku;
    }

    public OrderItem setSku(String sku) {
        this.sku = sku;
        return this;
    }

    public String getImage() {
        return image;
    }

    public OrderItem setImage(String image) {
        this.image = image;
        return this;
    }

    public Double getWeight() {
        return weight;
    }

    public OrderItem setWeight(Double weight) {
        this.weight = weight;
        return this;
    }

    public Dimensions getDimensions() {
        return dimensions;
    }

    public OrderItem setDimensions(Dimensions dimensions) {
        this.dimensions = dimensions;
        return this;
    }

    public String getStatus() {
        return status;
    }

    public OrderItem setStatus(String status) {
        this.status = status;
        return this;
    }

    public Double getDiscount() {
        return discount;
    }

    public OrderItem setDiscount(Double discount) {
        this.discount = discount;
        return this;
    }

    public Double getTax() {
        return tax;
    }

    public OrderItem setTax(Double tax) {
        this.tax = tax;
        return this;
    }

    public Double getTaxRate() {
        return taxRate;
    }

    public OrderItem setTaxRate(Double taxRate) {
        this.taxRate = taxRate;
        return this;
    }
}
