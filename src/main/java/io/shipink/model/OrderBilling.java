package io.shipink.model;

public class OrderBilling {
    private String id;
    private String name;
    private String surname;
    private String company;
    private String email;
    private String phone;
    private String taxId;
    private Double subTotal;
    private Double shipping;
    private Integer shippingTaxRate;
    private Double tax;
    private Double discount;
    private Double total;
    private String currency;
    private String externalId;
    private Address address;
    private String invoiceStatus;

    public String getId() {
        return id;
    }

    public OrderBilling setId(String id) {
        this.id = id;
        return this;
    }

    public String getName() {
        return name;
    }

    public OrderBilling setName(String name) {
        this.name = name;
        return this;
    }

    public String getSurname() {
        return surname;
    }

    public OrderBilling setSurname(String surname) {
        this.surname = surname;
        return this;
    }

    public String getCompany() {
        return company;
    }

    public OrderBilling setCompany(String company) {
        this.company = company;
        return this;
    }

    public String getEmail() {
        return email;
    }

    public OrderBilling setEmail(String email) {
        this.email = email;
        return this;
    }

    public String getPhone() {
        return phone;
    }

    public OrderBilling setPhone(String phone) {
        this.phone = phone;
        return this;
    }

    public String getTaxId() {
        return taxId;
    }

    public OrderBilling setTaxId(String taxId) {
        this.taxId = taxId;
        return this;
    }

    public Double getSubTotal() {
        return subTotal;
    }

    public OrderBilling setSubTotal(Double subTotal) {
        this.subTotal = subTotal;
        return this;
    }

    /** Shipping fee, excluding VAT. */
    public Double getShipping() {
        return shipping;
    }

    public OrderBilling setShipping(Double shipping) {
        this.shipping = shipping;
        return this;
    }

    /** VAT % for shipping; 20 when omitted. */
    public Integer getShippingTaxRate() {
        return shippingTaxRate;
    }

    public OrderBilling setShippingTaxRate(Integer shippingTaxRate) {
        this.shippingTaxRate = shippingTaxRate;
        return this;
    }

    public Double getTax() {
        return tax;
    }

    public OrderBilling setTax(Double tax) {
        this.tax = tax;
        return this;
    }

    public Double getDiscount() {
        return discount;
    }

    public OrderBilling setDiscount(Double discount) {
        this.discount = discount;
        return this;
    }

    public Double getTotal() {
        return total;
    }

    public OrderBilling setTotal(Double total) {
        this.total = total;
        return this;
    }

    public String getCurrency() {
        return currency;
    }

    public OrderBilling setCurrency(String currency) {
        this.currency = currency;
        return this;
    }

    public String getExternalId() {
        return externalId;
    }

    public OrderBilling setExternalId(String externalId) {
        this.externalId = externalId;
        return this;
    }

    public Address getAddress() {
        return address;
    }

    public OrderBilling setAddress(Address address) {
        this.address = address;
        return this;
    }

    public String getInvoiceStatus() {
        return invoiceStatus;
    }

    public OrderBilling setInvoiceStatus(String invoiceStatus) {
        this.invoiceStatus = invoiceStatus;
        return this;
    }
}
