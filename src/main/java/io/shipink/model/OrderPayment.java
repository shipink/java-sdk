package io.shipink.model;

public class OrderPayment {
    private String method;
    private String status;
    private String type;

    /** See PaymentMethod. */
    public String getMethod() {
        return method;
    }

    public OrderPayment setMethod(String method) {
        this.method = method;
        return this;
    }

    /** Pending, completed, unknown. */
    public String getStatus() {
        return status;
    }

    public OrderPayment setStatus(String status) {
        this.status = status;
        return this;
    }

    /** Cash on delivery only: cash or credit-card. */
    public String getType() {
        return type;
    }

    public OrderPayment setType(String type) {
        this.type = type;
        return this;
    }
}
