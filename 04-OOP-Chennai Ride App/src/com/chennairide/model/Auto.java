package com.chennairide.model;

import java.time.LocalTime;

public class Auto extends Vehicle {
    public Auto(String plateNumber, String model) {
        super(plateNumber, model, VehicleType.AUTO);
    }
    @Override protected double baseFare() { return 30; }
    @Override protected double perKmRate() { return 14; }
    @Override public int getCapacity() { return 3; }

    /** Chennai autos charge 50% extra at night (10 PM - 5 AM). */
    @Override
    protected double surcharge(double subtotal, LocalTime time) {
        boolean night = time.isAfter(LocalTime.of(22, 0)) || time.isBefore(LocalTime.of(5, 0));
        return night ? subtotal * 0.5 : 0;
    }
}
