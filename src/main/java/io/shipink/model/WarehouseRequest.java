package io.shipink.model;

/** The body of POST /warehouses (name, person name, phone and address required) and PUT /warehouses/{id} (null fields are not sent). */
public class WarehouseRequest {
    private String name;
    private String personName;
    private Company company;
    private Phone phone;
    private Email email;
    private Address address;

    public String getName() {
        return name;
    }

    public WarehouseRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getPersonName() {
        return personName;
    }

    public WarehouseRequest setPersonName(String personName) {
        this.personName = personName;
        return this;
    }

    public Company getCompany() {
        return company;
    }

    public WarehouseRequest setCompany(Company company) {
        this.company = company;
        return this;
    }

    public Phone getPhone() {
        return phone;
    }

    public WarehouseRequest setPhone(Phone phone) {
        this.phone = phone;
        return this;
    }

    public Email getEmail() {
        return email;
    }

    public WarehouseRequest setEmail(Email email) {
        this.email = email;
        return this;
    }

    public Address getAddress() {
        return address;
    }

    public WarehouseRequest setAddress(Address address) {
        this.address = address;
        return this;
    }
}
