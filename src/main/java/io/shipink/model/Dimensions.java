package io.shipink.model;

public class Dimensions {
    private Double length;
    private Double width;
    private Double height;

    public Double getLength() {
        return length;
    }

    public Dimensions setLength(Double length) {
        this.length = length;
        return this;
    }

    public Double getWidth() {
        return width;
    }

    public Dimensions setWidth(Double width) {
        this.width = width;
        return this;
    }

    public Double getHeight() {
        return height;
    }

    public Dimensions setHeight(Double height) {
        this.height = height;
        return this;
    }
}
