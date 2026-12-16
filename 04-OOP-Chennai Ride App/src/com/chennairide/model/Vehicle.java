package com.chennairide.model;

import java.time.LocalTime;

/**
 * ABSTRACTION: common blueprint for every vehicle.
 * ENCAPSULATION: fields are private, accessed via getters.
 * POLYMORPHISM: subclasses supply their own rates and surcharges.
 */
public abstract class Vehicle {
    private final String plateNumber;
    private final String model;
    private final VehicleType type;

    protected Vehicle(String plateNumber, String model, VehicleType type) {
        this.plateNumber = plateNumber;
        this.model = model;
        this.type = type;
    }

    protected abstract double baseFare();
    protected abstract double perKmRate();
    public abstract int getCapacity();

    /** Hook method: subclasses may add surcharges (night charge, tax...). */
    protected double surcharge(double subtotal, LocalTime time) {
        return 0;
    }

    /** Template method: same algorithm, different behaviour per vehicle. */
    public final double calculateFare(double distanceKm, LocalTime time) {
        double subtotal = baseFare() + perKmRate() * distanceKm;
        double total = subtotal + surcharge(subtotal, time);
        return Math.round(total * 100.0) / 100.0;
    }

    public String getPlateNumber() { return plateNumber; }
    public String getModel() { return model; }
    public VehicleType getType() { return type; }

    @Override
    public String toString() {
        return type.getLabel() + " - " + model + " (" + plateNumber + ")";
    }
}
