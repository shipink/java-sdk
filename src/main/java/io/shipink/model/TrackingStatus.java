package io.shipink.model;

import java.time.Instant;

public class TrackingStatus {
    private String code;
    private String detail;
    private String message;
    private String location;
    private Instant date;
    private CarrierStatus carrier;

    /** See TrackingStatusCode. */
    public String getCode() {
        return code;
    }

    public TrackingStatus setCode(String code) {
        this.code = code;
        return this;
    }

    public String getDetail() {
        return detail;
    }

    public TrackingStatus setDetail(String detail) {
        this.detail = detail;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public TrackingStatus setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getLocation() {
        return location;
    }

    public TrackingStatus setLocation(String location) {
        this.location = location;
        return this;
    }

    public Instant getDate() {
        return date;
    }

    public TrackingStatus setDate(Instant date) {
        this.date = date;
        return this;
    }

    /** Raw status reported by the carrier. */
    public CarrierStatus getCarrier() {
        return carrier;
    }

    public TrackingStatus setCarrier(CarrierStatus carrier) {
        this.carrier = carrier;
        return this;
    }
}
