package com.chennairide.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Ride {
    private final int id;
    private final Rider rider;
    private final Driver driver;
    private final Location pickup;
    private final Location drop;
    private final double distanceKm;
    private final double fare;
    private final PaymentMethod paymentMethod;
    private final LocalDateTime bookedAt = LocalDateTime.now();
    private RideStatus status = RideStatus.ACCEPTED;

    public Ride(int id, Rider rider, Driver driver, Location pickup, Location drop,
                double distanceKm, double fare, PaymentMethod paymentMethod) {
        this.id = id;
        this.rider = rider;
        this.driver = driver;
        this.pickup = pickup;
        this.drop = drop;
        this.distanceKm = distanceKm;
        this.fare = fare;
        this.paymentMethod = paymentMethod;
    }

    public int getId() { return id; }
    public Rider getRider() { return rider; }
    public Driver getDriver() { return driver; }
    public Location getPickup() { return pickup; }
    public Location getDrop() { return drop; }
    public double getDistanceKm() { return distanceKm; }
    public double getFare() { return fare; }
    public PaymentMethod getPaymentMethod() { return paymentMethod; }
    public RideStatus getStatus() { return status; }
    public void setStatus(RideStatus status) { this.status = status; }

    @Override
    public String toString() {
        return String.format("#%d | %s -> %s | %.1f km | Rs.%.2f | %s | %s | %s | %s",
                id, pickup, drop, distanceKm, fare, driver.getVehicle().getType().getLabel(),
                paymentMethod, status,
                bookedAt.format(DateTimeFormatter.ofPattern("dd MMM HH:mm")));
    }
}
