package com.chennairide.model;

import java.time.LocalTime;

public class PremiumCab extends Vehicle {
    public PremiumCab(String plateNumber, String model) {
        super(plateNumber, model, VehicleType.PREMIUM);
    }
    @Override protected double baseFare() { return 80; }
    @Override protected double perKmRate() { return 28; }
    @Override public int getCapacity() { return 4; }

    /** 5% service tax on premium rides. */
    @Override
    protected double surcharge(double subtotal, LocalTime time) {
        return subtotal * 0.05;
    }
}
