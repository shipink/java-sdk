package io.shipink.model;

public class AddressBookEntry {
    private String id;
    private String userId;
    private String name;
    private String company;
    private String taxId;
    private String salesChannelCustomerId;
    private Phone phone;
    private Email email;
    private Address address;
    private AddressBilling billing;

    public String getId() {
        return id;
    }

    public AddressBookEntry setId(String id) {
        this.id = id;
        return this;
    }

    public String getUserId() {
        return userId;
    }

    public AddressBookEntry setUserId(String userId) {
        this.userId = userId;
        return this;
    }

    public String getName() {
        return name;
    }

    public AddressBookEntry setName(String name) {
        this.name = name;
        return this;
    }

    public String getCompany() {
        return company;
    }

    public AddressBookEntry setCompany(String company) {
        this.company = company;
        return this;
    }

    public String getTaxId() {
        return taxId;
    }

    public AddressBookEntry setTaxId(String taxId) {
        this.taxId = taxId;
        return this;
    }

    public String getSalesChannelCustomerId() {
        return salesChannelCustomerId;
    }

    public AddressBookEntry setSalesChannelCustomerId(String salesChannelCustomerId) {
        this.salesChannelCustomerId = salesChannelCustomerId;
        return this;
    }

    public Phone getPhone() {
        return phone;
    }

    public AddressBookEntry setPhone(Phone phone) {
        this.phone = phone;
        return this;
    }

    public Email getEmail() {
        return email;
    }

    public AddressBookEntry setEmail(Email email) {
        this.email = email;
        return this;
    }

    public Address getAddress() {
        return address;
    }

    public AddressBookEntry setAddress(Address address) {
        this.address = address;
        return this;
    }

    public AddressBilling getBilling() {
        return billing;
    }

    public AddressBookEntry setBilling(AddressBilling billing) {
        this.billing = billing;
        return this;
    }
}
