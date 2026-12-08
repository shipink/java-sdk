package io.shipink.model;

import com.fasterxml.jackson.databind.JsonNode;
import java.util.List;

public class CarrierServiceConditions {
    private DesiRange desi;
    private List<JsonNode> location;

    public DesiRange getDesi() {
        return desi;
    }

    public CarrierServiceConditions setDesi(DesiRange desi) {
        this.desi = desi;
        return this;
    }

    /** Supported locations, as raw JSON. */
    public List<JsonNode> getLocation() {
        return location;
    }

    public CarrierServiceConditions setLocation(List<JsonNode> location) {
        this.location = location;
        return this;
    }
}
