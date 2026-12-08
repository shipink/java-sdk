package io.shipink.model;

import java.time.Instant;

public class ShipmentLabel {
    private String id;
    private String process;
    private Instant readyAt;
    private String pdf;
    private String png;
    private String zpl;

    public String getId() {
        return id;
    }

    public ShipmentLabel setId(String id) {
        this.id = id;
        return this;
    }

    /** "ready" once it can be downloaded. */
    public String getProcess() {
        return process;
    }

    public ShipmentLabel setProcess(String process) {
        this.process = process;
        return this;
    }

    public Instant getReadyAt() {
        return readyAt;
    }

    public ShipmentLabel setReadyAt(Instant readyAt) {
        this.readyAt = readyAt;
        return this;
    }

    /** Returns 404 until the label is ready. */
    public String getPdf() {
        return pdf;
    }

    public ShipmentLabel setPdf(String pdf) {
        this.pdf = pdf;
        return this;
    }

    public String getPng() {
        return png;
    }

    public ShipmentLabel setPng(String png) {
        this.png = png;
        return this;
    }

    public String getZpl() {
        return zpl;
    }

    public ShipmentLabel setZpl(String zpl) {
        this.zpl = zpl;
        return this;
    }

    /** Whether the label can be downloaded. */
    public boolean isReady() {
        return "ready".equals(process);
    }
}
