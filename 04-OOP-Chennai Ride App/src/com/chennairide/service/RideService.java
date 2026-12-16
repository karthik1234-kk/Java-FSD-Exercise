package com.chennairide.service;

import com.chennairide.exception.NoDriverAvailableException;
import com.chennairide.exception.RideException;
import com.chennairide.model.*;

import java.time.LocalTime;
import java.util.*;
import java.util.stream.Collectors;

/** Business logic of the app. Depends only on the model layer. */
public class RideService {
    private final List<Driver> drivers = new ArrayList<>();
    private final Map<Integer, Ride> rides = new LinkedHashMap<>();
    private int nextRideId = 1001;

    public void addDriver(Driver driver) {
        drivers.add(driver);
    }

    public List<Driver> getDrivers() {
        return Collections.unmodifiableList(drivers);
    }

    /** Fare estimate for a vehicle type (POLYMORPHISM: right calculateFare is chosen at runtime). */
    public double estimateFare(Location pickup, Location drop, VehicleType type) {
        Vehicle sample = type.create("EST", "estimate");
        return sample.calculateFare(pickup.distanceTo(drop), LocalTime.now());
    }

    public Ride bookRide(Rider rider, Location pickup, Location drop,
                         VehicleType type, PaymentMethod method) {
        if (pickup == drop) {
            throw new RideException("Pickup and drop cannot be the same place.");
        }
        Driver driver = findNearestDriver(pickup, type);
        driver.setAvailable(false);

        double distance = pickup.distanceTo(drop);
        double fare = driver.getVehicle().calculateFare(distance, LocalTime.now());
        Ride ride = new Ride(nextRideId++, rider, driver, pickup, drop, distance, fare, method);
        rides.put(ride.getId(), ride);
        return ride;
    }

    private Driver findNearestDriver(Location pickup, VehicleType type) {
        return drivers.stream()
                .filter(Driver::isAvailable)
                .filter(d -> d.getVehicle().getType() == type)
                .min(Comparator.comparingDouble(d -> d.getCurrentLocation().distanceTo(pickup)))
                .orElseThrow(() -> new NoDriverAvailableException(
                        "No " + type.getLabel() + " available near " + pickup + " right now."));
    }

    public Ride completeRide(int rideId) {
        Ride ride = getActiveRide(rideId);
        // Pay first: if the wallet is short, an exception is thrown and the ride stays ACCEPTED.
        ride.getRider().pay(ride.getFare(), ride.getPaymentMethod());
        ride.setStatus(RideStatus.COMPLETED);
        Driver driver = ride.getDriver();
        driver.setCurrentLocation(ride.getDrop());
        driver.setAvailable(true);
        driver.incrementCompletedRides();
        return ride;
    }

    public Ride cancelRide(int rideId) {
        Ride ride = getActiveRide(rideId);
        ride.setStatus(RideStatus.CANCELLED);
        ride.getDriver().setAvailable(true);
        return ride;
    }

    public void rateDriver(int rideId, int stars) {
        Ride ride = rides.get(rideId);
        if (ride == null || ride.getStatus() != RideStatus.COMPLETED) {
            throw new RideException("Only completed rides can be rated.");
        }
        ride.getDriver().addRating(stars);
    }

    public List<Ride> getRidesFor(Rider rider) {
        return rides.values().stream()
                .filter(r -> r.getRider() == rider)
                .collect(Collectors.toList());
    }

    public Optional<Ride> getActiveRideFor(Rider rider) {
        return getRidesFor(rider).stream()
                .filter(r -> r.getStatus() == RideStatus.ACCEPTED)
                .findFirst();
    }

    private Ride getActiveRide(int rideId) {
        Ride ride = rides.get(rideId);
        if (ride == null) throw new RideException("Ride #" + rideId + " not found.");
        if (ride.getStatus() != RideStatus.ACCEPTED) {
            throw new RideException("Ride #" + rideId + " is already " + ride.getStatus() + ".");
        }
        return ride;
    }
}
