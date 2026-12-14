
package com.ridehailing.service;

import java.time.LocalDateTime;
import java.util.Objects;

import com.ridehailing.model.common.Location;
import com.ridehailing.model.common.Money;
import com.ridehailing.model.ride.Ride;
import com.ridehailing.model.ride.RideStatus;
import com.ridehailing.model.user.Captain;

public class RideLifecycleService {

    public void markCaptainArrived(Ride ride) {

        Objects.requireNonNull(ride);
        ride.markCaptainArrived();
    }

    public void startRide(Ride ride) {

        Objects.requireNonNull(ride);
        ride.startRide();
    }

    public void markPaymentPending(Ride ride) {

        Objects.requireNonNull(ride);
        ride.markPaymentPending();
    }

    public void completeRide(
            Ride ride,
            Money finalFare,
            LocalDateTime completionTime) {

        Objects.requireNonNull(ride);
        Objects.requireNonNull(finalFare);
        Objects.requireNonNull(completionTime);

        if (ride.getStatus() != RideStatus.PAYMENT_PENDING) {
            throw new IllegalStateException(
                    "Payment must be pending before completion");
        }

        Captain captain = ride.getCaptain();

        if (captain == null) {
            throw new IllegalStateException(
                    "Ride has no assigned captain");
        }

        ride.completeRide(finalFare, completionTime);

        captain.finishRide(
                ride.getDestination(),
                completionTime);
    }

    public void updateCaptainAtPickup(Ride ride) {

        Objects.requireNonNull(ride);

        Captain captain = ride.getCaptain();

        if (captain == null) {
            throw new IllegalStateException(
                    "No captain assigned");
        }

        captain.reachPickup(ride.getPickup());
    }
}
