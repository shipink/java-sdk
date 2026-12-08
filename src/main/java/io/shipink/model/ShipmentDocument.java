package io.shipink.model;

import com.fasterxml.jackson.databind.JsonNode;
import java.util.List;

public class ShipmentDocument {
    private List<ShipmentLabel> labels;
    private DocumentLink customsDeclaration;
    private SalesInvoice salesInvoice;
    private JsonNode proforma;
    private DocumentLink etgbForm;

    public List<ShipmentLabel> getLabels() {
        return labels;
    }

    public ShipmentDocument setLabels(List<ShipmentLabel> labels) {
        this.labels = labels;
        return this;
    }

    public DocumentLink getCustomsDeclaration() {
        return customsDeclaration;
    }

    public ShipmentDocument setCustomsDeclaration(DocumentLink customsDeclaration) {
        this.customsDeclaration = customsDeclaration;
        return this;
    }

    public SalesInvoice getSalesInvoice() {
        return salesInvoice;
    }

    public ShipmentDocument setSalesInvoice(SalesInvoice salesInvoice) {
        this.salesInvoice = salesInvoice;
        return this;
    }

    public JsonNode getProforma() {
        return proforma;
    }

    public ShipmentDocument setProforma(JsonNode proforma) {
        this.proforma = proforma;
        return this;
    }

    /** Exports from Turkey only. */
    public DocumentLink getEtgbForm() {
        return etgbForm;
    }

    public ShipmentDocument setEtgbForm(DocumentLink etgbForm) {
        this.etgbForm = etgbForm;
        return this;
    }
}
