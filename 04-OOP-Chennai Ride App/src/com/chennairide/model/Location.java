package com.chennairide.model;

/** Popular Chennai locations with GPS coordinates. */
public enum Location {
    CENTRAL("Chennai Central", 13.0827, 80.2707),
    EGMORE("Egmore", 13.0732, 80.2609),
    MARINA("Marina Beach", 13.0500, 80.2824),
    MYLAPORE("Mylapore", 13.0368, 80.2676),
    T_NAGAR("T. Nagar", 13.0418, 80.2341),
    ANNA_NAGAR("Anna Nagar", 13.0850, 80.2101),
    ADYAR("Adyar", 13.0012, 80.2565),
    GUINDY("Guindy", 13.0067, 80.2206),
    VELACHERY("Velachery", 12.9815, 80.2180),
    AIRPORT("Chennai Airport", 12.9941, 80.1709),
    TAMBARAM("Tambaram", 12.9249, 80.1000),
    SHOLINGANALLUR("Sholinganallur (OMR)", 12.9010, 80.2279);

    private static final double EARTH_RADIUS_KM = 6371.0;
    private static final double ROAD_FACTOR = 1.3; // straight line -> approx road distance

    private final String displayName;
    private final double latitude;
    private final double longitude;

    Location(String displayName, double latitude, double longitude) {
        this.displayName = displayName;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public String getDisplayName() {
        return displayName;
    }

    /** Approximate road distance in km using the Haversine formula. */
    public double distanceTo(Location other) {
        double dLat = Math.toRadians(other.latitude - latitude);
        double dLon = Math.toRadians(other.longitude - longitude);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(latitude)) * Math.cos(Math.toRadians(other.latitude))
                * Math.sin(dLon / 2) * Math.sin(dLon / 2);
        double straight = 2 * EARTH_RADIUS_KM * Math.asin(Math.sqrt(a));
        return Math.round(straight * ROAD_FACTOR * 10.0) / 10.0;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
