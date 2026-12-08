package io.shipink.model;

import java.time.Instant;

public class SalesInvoice {
    private String id;
    private String no;
    private Instant date;
    private String url;

    public String getId() {
        return id;
    }

    public SalesInvoice setId(String id) {
        this.id = id;
        return this;
    }

    public String getNo() {
        return no;
    }

    public SalesInvoice setNo(String no) {
        this.no = no;
        return this;
    }

    public Instant getDate() {
        return date;
    }

    public SalesInvoice setDate(Instant date) {
        this.date = date;
        return this;
    }

    public String getUrl() {
        return url;
    }

    public SalesInvoice setUrl(String url) {
        this.url = url;
        return this;
    }
}
