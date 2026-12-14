
package com.ridehailing.check;

import com.ridehailing.model.vehicle.*;
import com.ridehailing.model.common.Money;

public class VehicleTest {

    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println(" CHENNAI RIDE APP - MILESTONE 2");
        System.out.println("==================================");

        // Create all four vehicle types
        Vehicle[] vehicles = {

            new Bike("TN-09-AB-1234", "Splendor"),

            new Auto("TN-10-CD-2345", "Bajaj Auto"),

            new CabEconomy("TN-11-EF-3456", "Swift Dzire"),

            new CabPremium("TN-12-GH-4567", "Toyota Innova")
        };

        // Test 1: Display vehicle information
        System.out.println("\n1. VEHICLE DETAILS");

        for (Vehicle vehicle : vehicles) {

            System.out.println(vehicle);
        }

        // Test 2: Fare calculation
        System.out.println("\n2. FARE CALCULATION");

        for (Vehicle vehicle : vehicles) {

            Money fare =
                    vehicle.calculateBaseFare(10, 25);

            System.out.println(
                    vehicle.getType().getDisplayName()
                    + " Fare: " + fare);
        }

        // Test 3: Minimum fare
        System.out.println("\n3. MINIMUM FARE TEST");

        Vehicle bike =
                new Bike("TN-13-JK-5678", "Honda");

        System.out.println(
                "Bike, 1 km, 3 min: "
                + bike.calculateBaseFare(1, 3));

        // Test 4: Travel time
        System.out.println("\n4. TRAVEL TIME");

        for (Vehicle vehicle : vehicles) {

            long normalTime =
                    vehicle.travelMinutes(10, false, false);

            long peakTime =
                    vehicle.travelMinutes(10, true, false);

            long congestedTime =
                    vehicle.travelMinutes(10, true, true);

            System.out.println(
                    vehicle.getType()
                    + " Normal: " + normalTime + " min"
                    + " | Peak: " + peakTime + " min"
                    + " | Congested: " + congestedTime + " min");
        }

        // Test 5: Vehicle capacity
        System.out.println("\n5. SEAT CAPACITY");

        for (Vehicle vehicle : vehicles) {

            System.out.println(
                    vehicle.getType()
                    + " Seats: " + vehicle.seatCapacity());
        }

        // Test 6: Vehicle type enum
        System.out.println("\n6. VEHICLE TYPE TEST");

        System.out.println(
                "Auto can carry 4: "
                + VehicleType.AUTO.canCarry(4));

        System.out.println(
                "Cab Economy can carry 4: "
                + VehicleType.CAB_ECONOMY.canCarry(4));

        // Test 7: Vehicle equality
        System.out.println("\n7. EQUALITY TEST");

        Vehicle v1 =
                new Bike("TN-14-LM-6789", "TVS");

        Vehicle v2 =
                new Bike("TN-14-LM-6789", "Different Model");

        System.out.println(
                "Same registration: " + v1.equals(v2));

        // Test 8: Invalid registration number
        System.out.println("\n8. INVALID REGISTRATION TEST");

        try {

            Vehicle invalid =
                    new Bike("KA-01-AB-1234", "Splendor");

        } catch (IllegalArgumentException e) {

            System.out.println(
                    "Correctly rejected: " + e.getMessage());
        }

        // Test 9: Cab features
        System.out.println("\n9. CAB FEATURES");

        CabPremium premium =
                new CabPremium("TN-15-NO-7890", "Innova");

        System.out.println(
                "Air conditioning: "
                + premium.hasAirConditioning());

        System.out.println(
                "Luggage capacity: "
                + premium.luggageCapacity());

        System.out.println("\n==================================");
        System.out.println(" MILESTONE 2 TEST COMPLETED");
        System.out.println("==================================");
    }
}
