package io.shipink.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.Instant;

/** A sender address. */
public class Warehouse {
    private String id;
    private String userId;
    private String name;
    private String personName;
    private Company company;
    private Phone phone;
    private Email email;
    private Address address;
    @JsonProperty("default")
    private Boolean isDefault;
    private Instant createdAt;
    private Instant updatedAt;
    private Instant deletedAt;

    public String getId() {
        return id;
    }

    public Warehouse setId(String id) {
        this.id = id;
        return this;
    }

    public String getUserId() {
        return userId;
    }

    public Warehouse setUserId(String userId) {
        this.userId = userId;
        return this;
    }

    public String getName() {
        return name;
    }

    public Warehouse setName(String name) {
        this.name = name;
        return this;
    }

    public String getPersonName() {
        return personName;
    }

    public Warehouse setPersonName(String personName) {
        this.personName = personName;
        return this;
    }

    public Company getCompany() {
        return company;
    }

    public Warehouse setCompany(Company company) {
        this.company = company;
        return this;
    }

    public Phone getPhone() {
        return phone;
    }

    public Warehouse setPhone(Phone phone) {
        this.phone = phone;
        return this;
    }

    public Email getEmail() {
        return email;
    }

    public Warehouse setEmail(Email email) {
        this.email = email;
        return this;
    }

    public Address getAddress() {
        return address;
    }

    public Warehouse setAddress(Address address) {
        this.address = address;
        return this;
    }

    public Boolean isDefault() {
        return isDefault;
    }

    public Warehouse setIsDefault(Boolean isDefault) {
        this.isDefault = isDefault;
        return this;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Warehouse setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public Warehouse setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public Instant getDeletedAt() {
        return deletedAt;
    }

    public Warehouse setDeletedAt(Instant deletedAt) {
        this.deletedAt = deletedAt;
        return this;
    }
}
