package io.shipink.model;

/** Values of ShipmentPayment.type and RateRequest.paymentType. */
public final class PaymentType {
    /** Shipping is paid by the sender (default). */
    public static final String SENDER = "Sender";

    /** Shipping is paid by the recipient. */
    public static final String RECIPIENT = "Recipient";

    /** Cash on delivery, collected in cash. */
    public static final String COD_CASH = "CODCash";

    /** Cash on delivery, collected by card. */
    public static final String COD_CREDIT = "CODCredit";

    private PaymentType() {}
}
