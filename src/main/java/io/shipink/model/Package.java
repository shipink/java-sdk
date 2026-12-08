package io.shipink.model;

/** One parcel. Weight and weight unit are required; send the dimensions too, because volumetric weight usually decides the price. */
public class Package {
    private Double weight;
    private String weightUnit;
    private Double length;
    private Double width;
    private Double height;
    private String dimensionUnit;

    public Double getWeight() {
        return weight;
    }

    public Package setWeight(Double weight) {
        this.weight = weight;
        return this;
    }

    /** Kg or lb. */
    public String getWeightUnit() {
        return weightUnit;
    }

    public Package setWeightUnit(String weightUnit) {
        this.weightUnit = weightUnit;
        return this;
    }

    public Double getLength() {
        return length;
    }

    public Package setLength(Double length) {
        this.length = length;
        return this;
    }

    public Double getWidth() {
        return width;
    }

    public Package setWidth(Double width) {
        this.width = width;
        return this;
    }

    public Double getHeight() {
        return height;
    }

    public Package setHeight(Double height) {
        this.height = height;
        return this;
    }

    /** Cm or in. */
    public String getDimensionUnit() {
        return dimensionUnit;
    }

    public Package setDimensionUnit(String dimensionUnit) {
        this.dimensionUnit = dimensionUnit;
        return this;
    }

    /** A package in kilograms and centimetres. */
    public static Package of(double weightKg, double lengthCm, double widthCm, double heightCm) {
        return new Package()
                .setWeight(weightKg)
                .setWeightUnit("kg")
                .setLength(lengthCm)
                .setWidth(widthCm)
                .setHeight(heightCm)
                .setDimensionUnit("cm");
    }
}
