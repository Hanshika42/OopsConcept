
package com.ridehailing.check;

import java.time.LocalDateTime;
import java.util.List;

import com.ridehailing.model.common.*;
import com.ridehailing.model.user.*;
import com.ridehailing.model.vehicle.*;
import com.ridehailing.model.ride.*;

import com.ridehailing.service.*;

public class Milestone2Test {

    public static void main(String[] args) throws Exception {

        System.out.println("================================");
        System.out.println(" CHENNAI RIDE APP - MILESTONE 2");
        System.out.println("================================");

        // TEST 1: CREATE CUSTOMER
        System.out.println("\n1. CUSTOMER REGISTRATION");

        Customer customer = new Customer(
                "Arun Kumar",
                "+91 98401 23456",
                ChennaiPlaces.EGMORE,
                "arun@upi"
        );

        System.out.println("Customer created: "
                + customer.getName());

        System.out.println("Customer ID: "
                + customer.getId());

        // TEST 2: CREATE VEHICLE
        System.out.println("\n2. VEHICLE REGISTRATION");

        Bike bike = new Bike(
                "TN-01-AB-1234",
                "Honda Activa",
                "Black"
        );

        System.out.println("Vehicle: " + bike);
        System.out.println("Vehicle type: "
                + bike.getType());

        // TEST 3: CREATE CAPTAIN
        System.out.println("\n3. CAPTAIN REGISTRATION");

        Captain captain = new Captain(
                "Ramesh",
                "+91 98401 23457",
                ChennaiPlaces.EGMORE,
                bike
        );

        System.out.println("Captain: "
                + captain.getName());

        System.out.println("Captain ID: "
                + captain.getId());

        System.out.println("Initial status: "
                + captain.getStatus());

        // TEST 4: KYC VERIFICATION
        System.out.println("\n4. CAPTAIN KYC");

        captain.verifyKyc();

        System.out.println("After KYC: "
                + captain.getStatus());

        // TEST 5: GO ONLINE
        System.out.println("\n5. CAPTAIN GOES ONLINE");

        captain.goOnline(
                ChennaiPlaces.EGMORE,
                LocalDateTime.now()
        );

        System.out.println("Captain status: "
                + captain.getStatus());

        // TEST 6: INITIALIZE SERVICES
        System.out.println("\n6. INITIALIZE SERVICES");

        FareCalculator fareCalculator =
                new FareCalculator();

        RideMatchingService matchingService =
                new RideMatchingService();

        RideService rideService =
                new RideService(
                        fareCalculator,
                        matchingService
                );

        System.out.println("Services initialized");

        // TEST 7: REQUEST RIDE
        System.out.println("\n7. CUSTOMER BOOKS RIDE");

        Ride ride = rideService.requestRide(
                customer,
                ChennaiPlaces.EGMORE,
                ChennaiPlaces.T_NAGAR,
                VehicleType.BIKE,
                1,
                List.of(captain)
        );

        System.out.println("Ride booked successfully!");

        System.out.println("Ride ID: "
                + ride.getRideId());

        System.out.println("Ride status: "
                + ride.getStatus());

        // TEST 8: CAPTAIN MATCHING
        System.out.println("\n8. CAPTAIN MATCHING");

        System.out.println("Assigned captain: "
                + ride.getCaptain().getName());

        System.out.println("Captain status: "
                + captain.getStatus());

        // TEST 9: FARE ESTIMATION
        System.out.println("\n9. FARE ESTIMATION");

        System.out.println("Estimated fare: "
                + ride.getEstimatedFare());

        // TEST 10: CUSTOMER RIDE HISTORY
        System.out.println("\n10. CUSTOMER RIDE HISTORY");

        System.out.println("Ride history size: "
                + customer.getRideHistory().size());

        System.out.println("Customer rides: "
                + rideService.getCustomerRides(customer).size());

        // TEST 11: ACTIVE RIDES
        System.out.println("\n11. ACTIVE RIDE TRACKING");

        System.out.println("Total rides: "
                + rideService.getRideCount());

        System.out.println("Active rides: "
                + rideService.getActiveRides().size());

        // TEST 12: FINAL VALIDATION
        System.out.println("\n12. VALIDATION");

        if (ride.getStatus() == RideStatus.CAPTAIN_ASSIGNED
                && ride.getCaptain().equals(captain)
                && captain.isOnRide()
                && customer.getRideHistory().size() == 1) {

            System.out.println("ALL BOOKING TESTS PASSED!");

        } else {
            throw new AssertionError(
                    "Milestone 2 validation failed");
        }

        System.out.println("\n================================");
        System.out.println(" MILESTONE 2 COMPLETED");
        System.out.println("================================");
    }
}
