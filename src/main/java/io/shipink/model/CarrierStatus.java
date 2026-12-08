package io.shipink.model;

public class CarrierStatus {
    private String code;
    private String detail;
    private String message;

    public String getCode() {
        return code;
    }

    public CarrierStatus setCode(String code) {
        this.code = code;
        return this;
    }

    public String getDetail() {
        return detail;
    }

    public CarrierStatus setDetail(String detail) {
        this.detail = detail;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public CarrierStatus setMessage(String message) {
        this.message = message;
        return this;
    }
}
