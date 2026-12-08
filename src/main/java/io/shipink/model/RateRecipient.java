package io.shipink.model;

public class RateRecipient {
    private String city;
    private String countryCode;
    private String state;
    private String stateCode;
    private String zip;

    public String getCity() {
        return city;
    }

    public RateRecipient setCity(String city) {
        this.city = city;
        return this;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public RateRecipient setCountryCode(String countryCode) {
        this.countryCode = countryCode;
        return this;
    }

    public String getState() {
        return state;
    }

    public RateRecipient setState(String state) {
        this.state = state;
        return this;
    }

    public String getStateCode() {
        return stateCode;
    }

    public RateRecipient setStateCode(String stateCode) {
        this.stateCode = stateCode;
        return this;
    }

    public String getZip() {
        return zip;
    }

    public RateRecipient setZip(String zip) {
        this.zip = zip;
        return this;
    }
}
