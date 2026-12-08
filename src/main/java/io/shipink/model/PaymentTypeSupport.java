package io.shipink.model;

/** Which payment types a carrier service supports. */
public class PaymentTypeSupport {
    private Boolean sender;
    private Boolean recipient;
    private Boolean codCash;
    private Boolean codCredit;

    public Boolean getSender() {
        return sender;
    }

    public PaymentTypeSupport setSender(Boolean sender) {
        this.sender = sender;
        return this;
    }

    public Boolean getRecipient() {
        return recipient;
    }

    public PaymentTypeSupport setRecipient(Boolean recipient) {
        this.recipient = recipient;
        return this;
    }

    public Boolean getCodCash() {
        return codCash;
    }

    public PaymentTypeSupport setCodCash(Boolean codCash) {
        this.codCash = codCash;
        return this;
    }

    public Boolean getCodCredit() {
        return codCredit;
    }

    public PaymentTypeSupport setCodCredit(Boolean codCredit) {
        this.codCredit = codCredit;
        return this;
    }
}
