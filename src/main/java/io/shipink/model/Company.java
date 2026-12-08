package io.shipink.model;

public class Company {
    private String name;
    private String taxId;
    private String taxOffice;

    public String getName() {
        return name;
    }

    public Company setName(String name) {
        this.name = name;
        return this;
    }

    public String getTaxId() {
        return taxId;
    }

    public Company setTaxId(String taxId) {
        this.taxId = taxId;
        return this;
    }

    public String getTaxOffice() {
        return taxOffice;
    }

    public Company setTaxOffice(String taxOffice) {
        this.taxOffice = taxOffice;
        return this;
    }
}
