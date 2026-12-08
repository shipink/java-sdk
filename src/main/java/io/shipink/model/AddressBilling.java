package io.shipink.model;

public class AddressBilling {
    private String name;
    private String surname;
    private String phone;
    private String email;
    private String taxId;
    private String company;
    private String externalId;
    private Address address;

    public String getName() {
        return name;
    }

    public AddressBilling setName(String name) {
        this.name = name;
        return this;
    }

    public String getSurname() {
        return surname;
    }

    public AddressBilling setSurname(String surname) {
        this.surname = surname;
        return this;
    }

    public String getPhone() {
        return phone;
    }

    public AddressBilling setPhone(String phone) {
        this.phone = phone;
        return this;
    }

    public String getEmail() {
        return email;
    }

    public AddressBilling setEmail(String email) {
        this.email = email;
        return this;
    }

    public String getTaxId() {
        return taxId;
    }

    public AddressBilling setTaxId(String taxId) {
        this.taxId = taxId;
        return this;
    }

    public String getCompany() {
        return company;
    }

    public AddressBilling setCompany(String company) {
        this.company = company;
        return this;
    }

    public String getExternalId() {
        return externalId;
    }

    public AddressBilling setExternalId(String externalId) {
        this.externalId = externalId;
        return this;
    }

    public Address getAddress() {
        return address;
    }

    public AddressBilling setAddress(Address address) {
        this.address = address;
        return this;
    }
}
