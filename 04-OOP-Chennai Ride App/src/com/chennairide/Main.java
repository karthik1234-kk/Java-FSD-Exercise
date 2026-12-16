package com.chennairide;

import com.chennairide.data.SampleData;
import com.chennairide.exception.RideException;
import com.chennairide.model.*;
import com.chennairide.service.RideService;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {
    private static final Scanner in = new Scanner(System.in);
    private static final RideService service = new RideService();

    public static void main(String[] args) {
        SampleData.load(service);

        System.out.println("=====================================");
        System.out.println("   CHENNAI RIDE APP  (Java OOP)");
        System.out.println("=====================================");
        System.out.print("Enter your name: ");
        String name = in.nextLine().trim();
        System.out.print("Enter your phone: ");
        String phone = in.nextLine().trim();
        Rider rider = new Rider(name.isEmpty() ? "Guest" : name, phone, 500);
        System.out.println("Welcome, " + rider.getName() + "! Wallet: Rs." + rider.getWalletBalance());

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Choose: ");
            try {
                switch (choice) {
                    case 1: bookRide(rider); break;
                    case 2: fareEstimate(); break;
                    case 3: finishRide(rider); break;
                    case 4: cancelRide(rider); break;
                    case 5: history(rider); break;
                    case 6: topUp(rider); break;
                    case 7: showDrivers(); break;
                    case 0: running = false; break;
                    default: System.out.println("Invalid choice.");
                }
            } catch (RideException | IllegalArgumentException e) {
                System.out.println("[!] " + e.getMessage());
            }
        }
        System.out.println("Thank you for riding with Chennai Ride App. Vanakkam!");
    }

    private static void printMenu() {
        System.out.println("\n----------- MENU -----------");
        System.out.println("1. Book a ride");
        System.out.println("2. Fare estimate");
        System.out.println("3. Complete current ride (pay + rate)");
        System.out.println("4. Cancel current ride");
        System.out.println("5. My ride history");
        System.out.println("6. Top up wallet");
        System.out.println("7. View drivers");
        System.out.println("0. Exit");
    }

    private static void bookRide(Rider rider) {
        if (service.getActiveRideFor(rider).isPresent()) {
            throw new RideException("You already have an ongoing ride. Complete or cancel it first.");
        }
        Location pickup = chooseLocation("Pickup");
        Location drop = chooseLocation("Drop");
        VehicleType type = chooseVehicle(pickup, drop);
        PaymentMethod method = choosePayment();

        Ride ride = service.bookRide(rider, pickup, drop, type, method);
        Driver d = ride.getDriver();
        System.out.println("\nRide booked!");
        System.out.println("  Ride ID : " + ride.getId());
        System.out.println("  Driver  : " + d.getName() + " (" + d.getPhone() + ") rating " + d.getRating());
        System.out.println("  Vehicle : " + d.getVehicle());
        System.out.printf("  Distance: %.1f km | Fare: Rs.%.2f | Pay by %s%n",
                ride.getDistanceKm(), ride.getFare(), method);
    }

    private static void fareEstimate() {
        Location pickup = chooseLocation("Pickup");
        Location drop = chooseLocation("Drop");
        showFares(pickup, drop);
    }

    private static void finishRide(Rider rider) {
        Optional<Ride> active = service.getActiveRideFor(rider);
        if (!active.isPresent()) {
            throw new RideException("No ongoing ride.");
        }
        Ride ride = service.completeRide(active.get().getId());
        System.out.printf("Reached %s! Paid Rs.%.2f via %s.%n", ride.getDrop(), ride.getFare(), ride.getPaymentMethod());
        int stars = readInt("Rate your driver (1-5): ");
        service.rateDriver(ride.getId(), stars);
        System.out.println("Thanks for rating " + ride.getDriver().getName() + "!");
    }

    private static void cancelRide(Rider rider) {
        Optional<Ride> active = service.getActiveRideFor(rider);
        if (!active.isPresent()) {
            throw new RideException("No ongoing ride.");
        }
        service.cancelRide(active.get().getId());
        System.out.println("Ride #" + active.get().getId() + " cancelled.");
    }

    private static void history(Rider rider) {
        List<Ride> rides = service.getRidesFor(rider);
        if (rides.isEmpty()) {
            System.out.println("No rides yet.");
            return;
        }
        rides.forEach(System.out::println);
    }

    private static void topUp(Rider rider) {
        int amount = readInt("Amount to add (Rs.): ");
        rider.topUp(amount);
        System.out.printf("Wallet balance: Rs.%.2f%n", rider.getWalletBalance());
    }

    private static void showDrivers() {
        for (Driver d : service.getDrivers()) {
            System.out.printf("%-8s | %-45s | %-16s | rating %.1f | %s%n",
                    d.getName(), d.getVehicle(), d.getCurrentLocation(), d.getRating(),
                    d.isAvailable() ? "Available" : "On ride");
        }
    }

    // ---------- helpers ----------

    private static Location chooseLocation(String label) {
        Location[] all = Location.values();
        System.out.println("\n" + label + " location:");
        for (int i = 0; i < all.length; i++) {
            System.out.printf("  %2d. %s%n", i + 1, all[i]);
        }
        while (true) {
            int n = readInt("Select " + label.toLowerCase() + ": ");
            if (n >= 1 && n <= all.length) return all[n - 1];
            System.out.println("Invalid number.");
        }
    }

    private static void showFares(Location pickup, Location drop) {
        System.out.printf("%nDistance %s -> %s: %.1f km%n", pickup, drop, pickup.distanceTo(drop));
        for (VehicleType t : VehicleType.values()) {
            System.out.printf("  %-14s Rs.%.2f%n", t.getLabel(), service.estimateFare(pickup, drop, t));
        }
    }

    private static VehicleType chooseVehicle(Location pickup, Location drop) {
        showFares(pickup, drop);
        VehicleType[] types = VehicleType.values();
        System.out.println("\nChoose vehicle:");
        for (int i = 0; i < types.length; i++) {
            System.out.printf("  %d. %s%n", i + 1, types[i].getLabel());
        }
        while (true) {
            int n = readInt("Select vehicle: ");
            if (n >= 1 && n <= types.length) return types[n - 1];
            System.out.println("Invalid number.");
        }
    }

    private static PaymentMethod choosePayment() {
        PaymentMethod[] methods = PaymentMethod.values();
        System.out.println("\nPayment method:");
        for (int i = 0; i < methods.length; i++) {
            System.out.printf("  %d. %s%n", i + 1, methods[i]);
        }
        while (true) {
            int n = readInt("Select payment: ");
            if (n >= 1 && n <= methods.length) return methods[n - 1];
            System.out.println("Invalid number.");
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = in.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }
}
