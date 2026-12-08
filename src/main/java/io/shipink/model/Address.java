package io.shipink.model;

/** A postal address. Street, city, state, zip and country code are required wherever an address is sent. */
public class Address {
    private String street;
    private String city;
    private String cityCode;
    private String state;
    private String stateCode;
    private String zip;
    private String country;
    private String countryCode;
    private String taxId;
    private String externalId;
    private String status;

    public String getStreet() {
        return street;
    }

    public Address setStreet(String street) {
        this.street = street;
        return this;
    }

    /** District, e.g. Maltepe. */
    public String getCity() {
        return city;
    }

    public Address setCity(String city) {
        this.city = city;
        return this;
    }

    public String getCityCode() {
        return cityCode;
    }

    public Address setCityCode(String cityCode) {
        this.cityCode = cityCode;
        return this;
    }

    /** Province, e.g. İstanbul. */
    public String getState() {
        return state;
    }

    public Address setState(String state) {
        this.state = state;
        return this;
    }

    public String getStateCode() {
        return stateCode;
    }

    public Address setStateCode(String stateCode) {
        this.stateCode = stateCode;
        return this;
    }

    public String getZip() {
        return zip;
    }

    public Address setZip(String zip) {
        this.zip = zip;
        return this;
    }

    public String getCountry() {
        return country;
    }

    public Address setCountry(String country) {
        this.country = country;
        return this;
    }

    /** ISO 3166-1 alpha-2, e.g. TR. */
    public String getCountryCode() {
        return countryCode;
    }

    public Address setCountryCode(String countryCode) {
        this.countryCode = countryCode;
        return this;
    }

    public String getTaxId() {
        return taxId;
    }

    public Address setTaxId(String taxId) {
        this.taxId = taxId;
        return this;
    }

    public String getExternalId() {
        return externalId;
    }

    public Address setExternalId(String externalId) {
        this.externalId = externalId;
        return this;
    }

    /** Address validation status. */
    public String getStatus() {
        return status;
    }

    public Address setStatus(String status) {
        this.status = status;
        return this;
    }
}
