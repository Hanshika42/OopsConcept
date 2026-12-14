
package com.ridehailing.check;

import com.ridehailing.model.common.Location;

public class LocationTest {

    public static void main(String[] args) {

        Location egmore =
                new Location("Egmore", 13.0732, 80.2609);

        Location tambaram =
                new Location("Tambaram", 12.9249, 80.1000);

        Location tnagar =
                new Location("T Nagar", 13.0418, 80.2341);

        // Test 1: Print locations
        System.out.println("LOCATION TEST");
        System.out.println("-------------------------");

        System.out.println(egmore);
        System.out.println(tambaram);

        // Test 2: Calculate distance
        double distance = egmore.distanceTo(tambaram);

        System.out.printf(
                "Egmore to Tambaram: %.2f km%n",
                distance);

        // Test 3: Check distance in kilometres
        System.out.println(
                "Within 20 km: " +
                egmore.isWithinKm(tambaram, 20));

        // Test 4: Check distance in metres
        System.out.println(
                "Within 1000 metres: " +
                egmore.isWithinMeters(tnagar, 1000));

        // Test 5: Find intermediate location
        Location halfway =
                egmore.pointTowards(
                        tambaram,
                        0.5,
                        "Halfway");

        System.out.println(
                "Halfway location: " + halfway);

        // Test 6: Test equality
        Location anotherEgmore =
                new Location(
                        "Another Egmore",
                        13.0732,
                        80.2609);

        System.out.println(
                "Same coordinates: " +
                egmore.equals(anotherEgmore));
    }
}
