package com.chennairide.data;

import com.chennairide.model.*;
import com.chennairide.service.RideService;

/** Seeds the app with Chennai drivers. */
public final class SampleData {
    private SampleData() {}

    public static void load(RideService s) {
        s.addDriver(new Driver("Murugan", "9840011111", VehicleType.BIKE.create("TN 09 AB 1234", "Honda Shine"), Location.T_NAGAR));
        s.addDriver(new Driver("Karthik", "9840022222", VehicleType.BIKE.create("TN 10 CD 5678", "TVS Apache"), Location.ADYAR));
        s.addDriver(new Driver("Selvam", "9840033333", VehicleType.AUTO.create("TN 07 AU 2211", "Bajaj RE"), Location.CENTRAL));
        s.addDriver(new Driver("Ravi", "9840044444", VehicleType.AUTO.create("TN 22 AU 3344", "Piaggio Ape"), Location.VELACHERY));
        s.addDriver(new Driver("Bala", "9840055555", VehicleType.CAB.create("TN 01 CB 4455", "Maruti Dzire"), Location.ANNA_NAGAR));
        s.addDriver(new Driver("Suresh", "9840066666", VehicleType.CAB.create("TN 02 CB 6677", "Hyundai Xcent"), Location.GUINDY));
        s.addDriver(new Driver("Imran", "9840077777", VehicleType.CAB.create("TN 14 CB 8899", "Toyota Etios"), Location.AIRPORT));
        s.addDriver(new Driver("Vignesh", "9840088888", VehicleType.PREMIUM.create("TN 11 PR 0001", "Honda City"), Location.MYLAPORE));
        s.addDriver(new Driver("Arun", "9840099999", VehicleType.PREMIUM.create("TN 12 PR 0002", "Toyota Camry"), Location.SHOLINGANALLUR));
    }
}
