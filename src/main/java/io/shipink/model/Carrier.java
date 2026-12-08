package io.shipink.model;

import java.util.List;

public class Carrier {
    private String id;
    private String name;
    private String logoUrl;
    private String phone;
    private List<String> availableServices;

    public String getId() {
        return id;
    }

    public Carrier setId(String id) {
        this.id = id;
        return this;
    }

    public String getName() {
        return name;
    }

    public Carrier setName(String name) {
        this.name = name;
        return this;
    }

    public String getLogoUrl() {
        return logoUrl;
    }

    public Carrier setLogoUrl(String logoUrl) {
        this.logoUrl = logoUrl;
        return this;
    }

    public String getPhone() {
        return phone;
    }

    public Carrier setPhone(String phone) {
        this.phone = phone;
        return this;
    }

    public List<String> getAvailableServices() {
        return availableServices;
    }

    public Carrier setAvailableServices(List<String> availableServices) {
        this.availableServices = availableServices;
        return this;
    }
}
