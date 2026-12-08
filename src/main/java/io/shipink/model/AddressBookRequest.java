package io.shipink.model;

/** The body of POST /addresses and PUT /addresses/{id}. Creating needs a name and an address with street, city, state and country code. On update, fields left null are not changed. */
public class AddressBookRequest {
    private String name;
    private String company;
    private String taxId;
    private String salesChannelCustomerId;
    private Phone phone;
    private Email email;
    private Address address;
    private AddressBilling billing;

    public String getName() {
        return name;
    }

    public AddressBookRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getCompany() {
        return company;
    }

    public AddressBookRequest setCompany(String company) {
        this.company = company;
        return this;
    }

    public String getTaxId() {
        return taxId;
    }

    public AddressBookRequest setTaxId(String taxId) {
        this.taxId = taxId;
        return this;
    }

    public String getSalesChannelCustomerId() {
        return salesChannelCustomerId;
    }

    public AddressBookRequest setSalesChannelCustomerId(String salesChannelCustomerId) {
        this.salesChannelCustomerId = salesChannelCustomerId;
        return this;
    }

    public Phone getPhone() {
        return phone;
    }

    public AddressBookRequest setPhone(Phone phone) {
        this.phone = phone;
        return this;
    }

    public Email getEmail() {
        return email;
    }

    public AddressBookRequest setEmail(Email email) {
        this.email = email;
        return this;
    }

    public Address getAddress() {
        return address;
    }

    public AddressBookRequest setAddress(Address address) {
        this.address = address;
        return this;
    }

    public AddressBilling getBilling() {
        return billing;
    }

    public AddressBookRequest setBilling(AddressBilling billing) {
        this.billing = billing;
        return this;
    }
}
