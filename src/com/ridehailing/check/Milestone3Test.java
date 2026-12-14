
package com.ridehailing.check;

import java.time.LocalDateTime;
import java.util.List;

import com.ridehailing.model.common.*;
import com.ridehailing.model.user.*;
import com.ridehailing.model.vehicle.*;
import com.ridehailing.model.ride.*;

import com.ridehailing.service.*;

public class Milestone3Test {

    public static void main(String[] args) throws Exception {

        System.out.println("================================");
        System.out.println(" CHENNAI RIDE APP - MILESTONE 3");
        System.out.println("================================");

        // 1. CREATE CUSTOMER
        Customer customer = new Customer(
                "Arun Kumar",
                "+91 98401 23456",
                ChennaiPlaces.EGMORE,
                "arun@upi"
        );

        // 2. CREATE VEHICLE
        Bike bike = new Bike(
                "TN-01-AB-1234",
                "Honda Activa"
        );

        // 3. CREATE CAPTAIN
        Captain captain = new Captain(
                "Ramesh",
                "+91 98401 23457",
                ChennaiPlaces.EGMORE,
                bike
        );

        captain.verifyKyc();

        captain.goOnline(
                ChennaiPlaces.EGMORE,
                LocalDateTime.now()
        );

        // 4. INITIALIZE SERVICES
        FareCalculator fareCalculator =
                new FareCalculator();

        RideMatchingService matchingService =
                new RideMatchingService();

        RideService rideService =
                new RideService(
                        fareCalculator,
                        matchingService
                );

        RideLifecycleService lifecycle =
                new RideLifecycleService();

        // 5. BOOK RIDE
        System.out.println("\n1. BOOKING RIDE");

        Ride ride = rideService.requestRide(
                customer,
                ChennaiPlaces.EGMORE,
                ChennaiPlaces.T_NAGAR,
                VehicleType.BIKE,
                1,
                List.of(captain)
        );

        System.out.println("Ride ID: " + ride.getRideId());
        System.out.println("Status: " + ride.getStatus());

        // 6. CAPTAIN REACHES PICKUP
        System.out.println("\n2. CAPTAIN REACHES PICKUP");

        lifecycle.updateCaptainAtPickup(ride);

        System.out.println("Captain location: "
                + captain.getLocation());

        // 7. CAPTAIN ARRIVES
        System.out.println("\n3. CAPTAIN ARRIVES");

        lifecycle.markCaptainArrived(ride);

        System.out.println("Status: " + ride.getStatus());

        // 8. START RIDE
        System.out.println("\n4. START RIDE");

        lifecycle.startRide(ride);

        System.out.println("Status: " + ride.getStatus());

        // 9. PAYMENT PENDING
        System.out.println("\n5. PAYMENT PENDING");

        lifecycle.markPaymentPending(ride);

        System.out.println("Status: " + ride.getStatus());

        // 10. COMPLETE RIDE
        System.out.println("\n6. COMPLETE RIDE");

        LocalDateTime completionTime =
                LocalDateTime.now().plusMinutes(30);

        Money finalFare = ride.getEstimatedFare();

        lifecycle.completeRide(
                ride,
                finalFare,
                completionTime
        );

        System.out.println("Status: " + ride.getStatus());

        System.out.println("Final fare: "
                + ride.getFinalFare());

        System.out.println("Completed at: "
                + ride.getCompletedAt());

        // 11. CAPTAIN STATUS
        System.out.println("\n7. CAPTAIN STATUS");

        System.out.println("Captain status: "
                + captain.getStatus());

        System.out.println("Captain location: "
                + captain.getLocation());

        // 12. VALIDATION
        System.out.println("\n8. FINAL VALIDATION");

        if (ride.getStatus() != RideStatus.COMPLETED) {
            throw new AssertionError("Ride not completed");
        }

        if (captain.isOnRide()) {
            throw new AssertionError(
                    "Captain still marked on ride");
        }

        if (captain.getStatus() != CaptainStatus.AVAILABLE) {
            throw new AssertionError(
                    "Captain is not available");
        }

        if (ride.getCompletedAt() == null) {
            throw new AssertionError(
                    "Completion timestamp missing");
        }

        System.out.println("ALL LIFECYCLE TESTS PASSED!");

        System.out.println("\n================================");
        System.out.println(" MILESTONE 3 COMPLETED");
        System.out.println("================================");
    }
}
