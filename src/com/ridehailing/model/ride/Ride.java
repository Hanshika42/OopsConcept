
package com.ridehailing.model.ride;

import java.time.LocalDateTime;
import java.util.Objects;

import com.ridehailing.model.common.Location;
import com.ridehailing.model.common.Money;
import com.ridehailing.model.user.Customer;
import com.ridehailing.model.user.Captain;
import com.ridehailing.model.vehicle.Vehicle;

public final class Ride {

    private final String rideId;

    private final Customer customer;
    private Captain captain;

    private final Vehicle vehicle;

    private final Location pickup;
    private final Location destination;

    private final int passengerCount;

    private RideStatus status;

    private final double distanceKm;

    private final Money estimatedFare;
    private Money finalFare;

    private final LocalDateTime requestedAt;

    private LocalDateTime completedAt;
    private LocalDateTime cancelledAt;

    private String cancellationReason;

    public Ride(
            String rideId,
            Customer customer,
            Vehicle vehicle,
            Location pickup,
            Location destination,
            int passengerCount,
            double distanceKm,
            Money estimatedFare,
            LocalDateTime requestedAt) {

        if (rideId == null || rideId.isBlank()) {
            throw new IllegalArgumentException("Invalid ride ID");
        }

        this.customer = Objects.requireNonNull(customer);
        this.vehicle = Objects.requireNonNull(vehicle);
        this.pickup = Objects.requireNonNull(pickup);
        this.destination = Objects.requireNonNull(destination);
        this.estimatedFare = Objects.requireNonNull(estimatedFare);
        this.requestedAt = Objects.requireNonNull(requestedAt);

        if (!vehicle.getType().canCarry(passengerCount)) {
            throw new IllegalArgumentException(
                    "Vehicle cannot accommodate passengers");
        }

        if (!Double.isFinite(distanceKm) || distanceKm <= 0) {
            throw new IllegalArgumentException(
                    "Invalid ride distance");
        }

        this.rideId = rideId;
        this.passengerCount = passengerCount;
        this.distanceKm = distanceKm;

        this.status = RideStatus.REQUESTED;
        this.finalFare = Money.ZERO;
    }

    // Getters

    public String getRideId() {
        return rideId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Captain getCaptain() {
        return captain;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public Location getPickup() {
        return pickup;
    }

    public Location getDestination() {
        return destination;
    }

    public int getPassengerCount() {
        return passengerCount;
    }

    public RideStatus getStatus() {
        return status;
    }

    public double getDistanceKm() {
        return distanceKm;
    }

    public Money getEstimatedFare() {
        return estimatedFare;
    }

    public Money getFinalFare() {
        return finalFare;
    }

    public LocalDateTime getRequestedAt() {
        return requestedAt;
    }

    public LocalDateTime getCompletedAt() {
        return completedAt;
    }

    public LocalDateTime getCancelledAt() {
        return cancelledAt;
    }

    public String getCancellationReason() {
        return cancellationReason;
    }

    // Captain assignment

    public void assignCaptain(Captain captain) {

        if (status != RideStatus.REQUESTED) {
            throw new IllegalStateException(
                    "Ride cannot be assigned in current state");
        }

        this.captain = Objects.requireNonNull(captain);

        status = RideStatus.CAPTAIN_ASSIGNED;
    }

    // Captain arrival

    public void markCaptainArrived() {

        requireStatus(RideStatus.CAPTAIN_ASSIGNED);

        status = RideStatus.CAPTAIN_ARRIVED;
    }

    // Start ride

    public void startRide() {

        requireStatus(RideStatus.CAPTAIN_ARRIVED);

        status = RideStatus.IN_PROGRESS;
    }

    // Payment pending

    public void markPaymentPending() {

        requireStatus(RideStatus.IN_PROGRESS);

        status = RideStatus.PAYMENT_PENDING;
    }

    // Complete ride

    public void completeRide(
            Money fare,
            LocalDateTime time) {

        requireStatus(RideStatus.PAYMENT_PENDING);

        Objects.requireNonNull(fare);
        Objects.requireNonNull(time);

        if (time.isBefore(requestedAt)) {
            throw new IllegalArgumentException(
                    "Invalid completion time");
        }

        if (time.isBefore(
                requestedAt)) {
            throw new IllegalArgumentException(
                    "Completion cannot precede request");
        }

        this.finalFare = fare;
        this.completedAt = time;

        status = RideStatus.COMPLETED;
    }

    // Cancel ride

    public void cancelRide(
            String reason,
            LocalDateTime time) {

        if (!status.canBeCancelled()) {
            throw new IllegalStateException(
                    "Ride cannot be cancelled now");
        }

        if (reason == null || reason.isBlank()) {
            throw new IllegalArgumentException(
                    "Cancellation reason required");
        }

        Objects.requireNonNull(time);

        if (time.isBefore(requestedAt)) {
            throw new IllegalArgumentException(
                    "Invalid cancellation time");
        }

        cancellationReason = reason;
        cancelledAt = time;

        status = RideStatus.CANCELLED;
    }

    private void requireStatus(RideStatus expected) {

        if (status != expected) {
            throw new IllegalStateException(
                    "Expected status " + expected
                    + " but found " + status);
        }
    }

    public boolean isCompleted() {
        return status == RideStatus.COMPLETED;
    }

    public boolean isCancelled() {
        return status == RideStatus.CANCELLED;
    }

    public boolean isActive() {
        return status.isActive();
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) return true;

        if (!(obj instanceof Ride)) return false;

        Ride other = (Ride) obj;

        return rideId.equals(other.rideId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(rideId);
    }

    @Override
    public String toString() {

        return "Ride ID: " + rideId
                + ", Customer: " + customer.getName()
                + ", Captain: "
                + (captain == null ? "Unassigned" : captain.getName())
                + ", Vehicle: " + vehicle.getType()
                + ", Pickup: " + pickup.getName()
                + ", Destination: " + destination.getName()
                + ", Distance: " + distanceKm + " km"
                + ", Status: " + status
                + ", Estimated Fare: " + estimatedFare
                + ", Final Fare: " + finalFare;
    }
}
