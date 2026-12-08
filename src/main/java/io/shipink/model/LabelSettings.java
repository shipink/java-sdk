package io.shipink.model;

public class LabelSettings {
    private String size;
    private String note;

    public String getSize() {
        return size;
    }

    public LabelSettings setSize(String size) {
        this.size = size;
        return this;
    }

    /** Free text printed on the label. */
    public String getNote() {
        return note;
    }

    public LabelSettings setNote(String note) {
        this.note = note;
        return this;
    }
}
