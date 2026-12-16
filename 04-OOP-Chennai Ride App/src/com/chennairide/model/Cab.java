package com.chennairide.model;

public class Cab extends Vehicle {
    public Cab(String plateNumber, String model) {
        super(plateNumber, model, VehicleType.CAB);
    }
    @Override protected double baseFare() { return 50; }
    @Override protected double perKmRate() { return 18; }
    @Override public int getCapacity() { return 4; }
}
