package io.shipink.model;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** The customs data of a shipment. */
public class ShipmentCustoms {
    private String incoterm;

    @JsonAnySetter
    private Map<String, JsonNode> other = new LinkedHashMap<>();

    /** See Incoterm. */
    public String getIncoterm() {
        return incoterm;
    }

    public ShipmentCustoms setIncoterm(String incoterm) {
        this.incoterm = incoterm;
        return this;
    }

    /** The fields the docs do not describe, as raw JSON. */
    public Map<String, JsonNode> getOther() {
        return other;
    }
}
