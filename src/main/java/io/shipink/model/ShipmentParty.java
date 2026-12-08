package io.shipink.model;

/** The sender or the recipient of a shipment. */
public class ShipmentParty {
    private String id;
    private String name;
    private String taxId;
    private String taxOffice;
    private String company;
    private Email email;
    private Phone phone;
    private Address address;
    private Address returnAddress;

    public String getId() {
        return id;
    }

    public ShipmentParty setId(String id) {
        this.id = id;
        return this;
    }

    public String getName() {
        return name;
    }

    public ShipmentParty setName(String name) {
        this.name = name;
        return this;
    }

    public String getTaxId() {
        return taxId;
    }

    public ShipmentParty setTaxId(String taxId) {
        this.taxId = taxId;
        return this;
    }

    public String getTaxOffice() {
        return taxOffice;
    }

    public ShipmentParty setTaxOffice(String taxOffice) {
        this.taxOffice = taxOffice;
        return this;
    }

    public String getCompany() {
        return company;
    }

    public ShipmentParty setCompany(String company) {
        this.company = company;
        return this;
    }

    public Email getEmail() {
        return email;
    }

    public ShipmentParty setEmail(Email email) {
        this.email = email;
        return this;
    }

    public Phone getPhone() {
        return phone;
    }

    public ShipmentParty setPhone(Phone phone) {
        this.phone = phone;
        return this;
    }

    public Address getAddress() {
        return address;
    }

    public ShipmentParty setAddress(Address address) {
        this.address = address;
        return this;
    }

    public Address getReturnAddress() {
        return returnAddress;
    }

    public ShipmentParty setReturnAddress(Address returnAddress) {
        this.returnAddress = returnAddress;
        return this;
    }
}
