package com.chennairide.model;

public class Bike extends Vehicle {
    public Bike(String plateNumber, String model) {
        super(plateNumber, model, VehicleType.BIKE);
    }
    @Override protected double baseFare() { return 20; }
    @Override protected double perKmRate() { return 8; }
    @Override public int getCapacity() { return 1; }
}
