
package com.ridehailing.model.common;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

public final class ServiceArea {

    private ServiceArea() {
        // Utility class
    }

    // Chennai Metro boundaries
    private static final double MIN_LATITUDE = 12.80;
    private static final double MAX_LATITUDE = 13.20;

    private static final double MIN_LONGITUDE = 80.00;
    private static final double MAX_LONGITUDE = 80.32;

    // Hotspot radius
    private static final double HOTSPOT_RADIUS_KM = 1.5;

    // Congestion radius
    private static final double CONGESTION_RADIUS_KM = 3.0;

    private static final List<Location> HOTSPOTS =
            List.of(
                    ChennaiPlaces.CHENNAI_CENTRAL,
                    ChennaiPlaces.KOYAMBEDU,
                    ChennaiPlaces.CHENNAI_AIRPORT
            );

    private static final List<Location> CONGESTED_ZONES =
            List.of(
                    ChennaiPlaces.T_NAGAR,
                    ChennaiPlaces.KOYAMBEDU,
                    ChennaiPlaces.PERUNGUDI,
                    ChennaiPlaces.SHOLINGANALLUR
            );

    // Check whether location is inside Chennai
    public static boolean isInside(Location location) {

        if (location == null) {
            return false;
        }

        return location.getLatitude() >= MIN_LATITUDE
                && location.getLatitude() <= MAX_LATITUDE
                && location.getLongitude() >= MIN_LONGITUDE
                && location.getLongitude() <= MAX_LONGITUDE;
    }

    // Check whether pickup and drop are both inside Chennai
    public static boolean isValidTrip(
            Location pickup,
            Location drop) {

        return isInside(pickup) && isInside(drop);
    }

    // Check whether location is near a hotspot
    public static boolean isHotspot(Location location) {

        if (location == null) {
            return false;
        }

        for (Location hotspot : HOTSPOTS) {

            if (location.isWithinKm(
                    hotspot, HOTSPOT_RADIUS_KM)) {

                return true;
            }
        }

        return false;
    }

    // Check whether location is in a congested zone
    public static boolean isCongestedZone(Location location) {

        if (location == null) {
            return false;
        }

        for (Location zone : CONGESTED_ZONES) {

            if (location.isWithinKm(
                    zone, CONGESTION_RADIUS_KM)) {

                return true;
            }
        }

        return false;
    }

    // Check peak hour
    public static boolean isPeakHour(LocalDateTime dateTime) {

        if (dateTime == null) {
            return false;
        }

        LocalTime time = dateTime.toLocalTime();

        boolean morningPeak =
                !time.isBefore(LocalTime.of(8, 0))
                && time.isBefore(LocalTime.of(11, 0));

        boolean eveningPeak =
                !time.isBefore(LocalTime.of(17, 0))
                && time.isBefore(LocalTime.of(21, 0));

        return morningPeak || eveningPeak;
    }
}
