package com.chennairide.model;

/** Vehicle categories, also acts as a simple factory for Vehicle objects. */
public enum VehicleType {
    BIKE("Bike"), AUTO("Auto"), CAB("Cab"), PREMIUM("Premium Sedan");

    private final String label;

    VehicleType(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    public Vehicle create(String plateNumber, String model) {
        switch (this) {
            case BIKE:    return new Bike(plateNumber, model);
            case AUTO:    return new Auto(plateNumber, model);
            case CAB:     return new Cab(plateNumber, model);
            default:      return new PremiumCab(plateNumber, model);
        }
    }
}
