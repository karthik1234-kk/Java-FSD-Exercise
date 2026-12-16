package com.chennairide.model;

public class Driver extends Person {
    private final Vehicle vehicle;
    private Location currentLocation;
    private boolean available = true;
    private int completedRides;
    private int totalStars;
    private int ratingCount;

    public Driver(String name, String phone, Vehicle vehicle, Location startLocation) {
        super(name, phone);
        this.vehicle = vehicle;
        this.currentLocation = startLocation;
    }

    @Override public String getRole() { return "Driver"; }

    public Vehicle getVehicle() { return vehicle; }
    public Location getCurrentLocation() { return currentLocation; }
    public void setCurrentLocation(Location location) { this.currentLocation = location; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
    public int getCompletedRides() { return completedRides; }
    public void incrementCompletedRides() { completedRides++; }

    public void addRating(int stars) {
        if (stars < 1 || stars > 5) {
            throw new IllegalArgumentException("Rating must be between 1 and 5");
        }
        totalStars += stars;
        ratingCount++;
    }

    public double getRating() {
        return ratingCount == 0 ? 5.0 : Math.round((double) totalStars / ratingCount * 10.0) / 10.0;
    }
}
