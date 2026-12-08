package io.shipink.model;

public class Customer {
    private String id;
    private String name;
    private String company;
    private String taxId;
    private String taxOffice;
    private Email email;
    private Phone phone;
    private Address address;

    public String getId() {
        return id;
    }

    public Customer setId(String id) {
        this.id = id;
        return this;
    }

    public String getName() {
        return name;
    }

    public Customer setName(String name) {
        this.name = name;
        return this;
    }

    public String getCompany() {
        return company;
    }

    public Customer setCompany(String company) {
        this.company = company;
        return this;
    }

    public String getTaxId() {
        return taxId;
    }

    public Customer setTaxId(String taxId) {
        this.taxId = taxId;
        return this;
    }

    public String getTaxOffice() {
        return taxOffice;
    }

    public Customer setTaxOffice(String taxOffice) {
        this.taxOffice = taxOffice;
        return this;
    }

    public Email getEmail() {
        return email;
    }

    public Customer setEmail(Email email) {
        this.email = email;
        return this;
    }

    public Phone getPhone() {
        return phone;
    }

    public Customer setPhone(Phone phone) {
        this.phone = phone;
        return this;
    }

    public Address getAddress() {
        return address;
    }

    public Customer setAddress(Address address) {
        this.address = address;
        return this;
    }
}
