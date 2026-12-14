
package com.ridehailing.check;

import java.time.LocalDateTime;

import com.ridehailing.model.common.*;

public class Milestone1Test {

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println(" CHENNAI RIDE APP - MILESTONE 1");
        System.out.println("================================");

        // TEST 1: MONEY
        System.out.println("\n1. MONEY TEST");

        Money m1 = Money.of("10.005");
        Money m2 = Money.of(20);

        System.out.println("Rounded Money: " + m1);
        System.out.println("Addition: " +
                m1.plus(Money.of(10)));

        System.out.println("Money Equality: " +
                Money.of(20).equals(m2));

        // TEST 2: LOCATION
        System.out.println("\n2. LOCATION TEST");

        Location egmore = ChennaiPlaces.EGMORE;
        Location tambaram = ChennaiPlaces.TAMBARAM;

        System.out.println("Pickup: " + egmore);
        System.out.println("Drop: " + tambaram);

        System.out.printf(
                "Distance: %.2f km%n",
                egmore.distanceTo(tambaram));

        System.out.println(
                "Within 30 km: " +
                egmore.isWithinKm(tambaram, 30));

        // TEST 3: CHENNAI PLACES
        System.out.println("\n3. CHENNAI PLACES");

        System.out.println(ChennaiPlaces.EGMORE);
        System.out.println(ChennaiPlaces.T_NAGAR);
        System.out.println(ChennaiPlaces.CHENNAI_AIRPORT);
        System.out.println(ChennaiPlaces.SHOLINGANALLUR);

        // TEST 4: SERVICE AREA
        System.out.println("\n4. SERVICE AREA TEST");

        System.out.println(
                "Egmore inside Chennai: " +
                ServiceArea.isInside(egmore));

        System.out.println(
                "Egmore to Tambaram valid: " +
                ServiceArea.isValidTrip(
                        egmore, tambaram));

        // TEST 5: HOTSPOT
        System.out.println("\n5. HOTSPOT TEST");

        System.out.println(
                "Central is hotspot: " +
                ServiceArea.isHotspot(
                        ChennaiPlaces.CHENNAI_CENTRAL));

        // TEST 6: CONGESTION
        System.out.println("\n6. CONGESTION TEST");

        System.out.println(
                "T Nagar congested: " +
                ServiceArea.isCongestedZone(
                        ChennaiPlaces.T_NAGAR));

        // TEST 7: PEAK HOURS
        System.out.println("\n7. PEAK HOUR TEST");

        LocalDateTime morning =
                LocalDateTime.of(2026, 12, 14, 9, 30);

        LocalDateTime afternoon =
                LocalDateTime.of(2026, 12, 14, 14, 30);

        System.out.println(
                "9:30 AM peak: " +
                ServiceArea.isPeakHour(morning));

        System.out.println(
                "2:30 PM peak: " +
                ServiceArea.isPeakHour(afternoon));

        // TEST 8: INTERMEDIATE POINT
        System.out.println("\n8. INTERMEDIATE LOCATION");

        Location halfway =
                egmore.pointTowards(
                        tambaram,
                        0.5,
                        "Halfway");

        System.out.println(halfway);

        System.out.println("\n================================");
        System.out.println(" MILESTONE 1 TEST COMPLETED");
        System.out.println("================================");
    }
}
