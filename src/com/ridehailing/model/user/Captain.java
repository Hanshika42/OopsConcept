
package com.ridehailing.model.user;

import java.util.Objects;

import com.ridehailing.model.common.Location;
import com.ridehailing.model.common.Money;
import com.ridehailing.model.vehicle.Vehicle;
import com.ridehailing.exception.CaptainBusyException;
import com.ridehailing.exception.CaptainNotEligibleException;

public class Captain extends User {

    private static int nextId = 2001;

    private final Vehicle vehicle;

    private CaptainStatus status =
            CaptainStatus.KYC_PENDING;

    private final double maxPreferredTripKm;

    private Money duesOwed = Money.ZERO;

    private int offersReceived;
    private int offersAccepted;

    private java.time.LocalDateTime lastDropTime;

    private boolean onRide;

    // Constructor 1: Simple captain
    public Captain(
            String name,
            String phone,
            Location location,
            Vehicle vehicle) {

        this(name, phone, location, vehicle, 60);
    }

    // Constructor 2: Preferred trip length
    public Captain(
            String name,
            String phone,
            Location location,
            Vehicle vehicle,
            double maxPreferredTripKm) {

        this(
                name,
                phone,
                location,
                vehicle,
                maxPreferredTripKm,
                0,
                0,
                Money.ZERO);
    }

    // Constructor 3: Existing captain
    public Captain(
            String name,
            String phone,
            Location location,
            Vehicle vehicle,
            double maxPreferredTripKm,
            int pastRatingCount,
            int pastRatingTotal,
            Money openingDues) {
        super(
                "CAP-" + nextId++,
                name,
                phone,
                location,
                pastRatingCount,
                pastRatingTotal);


        this.vehicle = Objects.requireNonNull(vehicle);

        if (!Double.isFinite(maxPreferredTripKm) ||
                maxPreferredTripKm <= 0) {

            throw new IllegalArgumentException(
                    "Preferred trip distance must be positive");
        }

        if (pastRatingCount < 0 ||
                pastRatingTotal < 0 ||
                pastRatingTotal > pastRatingCount * 5) {

            throw new IllegalArgumentException(
                    "Invalid past ratings");
        }

        this.maxPreferredTripKm = maxPreferredTripKm;

        this.duesOwed = Objects.requireNonNull(openingDues);

        if (openingDues.isGreaterThan(Money.of(0))) {
            // Opening dues are allowed.
        }

    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public CaptainStatus getStatus() {
        return status;
    }

    public double getMaxPreferredTripKm() {
        return maxPreferredTripKm;
    }

    public Money getDuesOwed() {
        return duesOwed;
    }

    public boolean isOnRide() {
        return onRide;
    }

    public java.time.LocalDateTime getLastDropTime() {
        return lastDropTime;
    }

    public int getOffersReceived() {
        return offersReceived;
    }

    public int getOffersAccepted() {
        return offersAccepted;
    }

    public double getAcceptanceRate() {

        if (offersReceived == 0) {
            return 0;
        }

        return offersAccepted * 100.0 / offersReceived;
    }

    public void recordOffer() {
        offersReceived++;
    }

    public void recordAcceptance() {
        offersAccepted++;
    }

    public void verifyKyc() {

        if (status != CaptainStatus.KYC_PENDING) {
            throw new IllegalStateException(
                    "KYC already processed");
        }

        status = CaptainStatus.OFFLINE;
    }

    public void goOnline(
            Location location,
            java.time.LocalDateTime time)
            throws CaptainNotEligibleException {

        if (status != CaptainStatus.OFFLINE) {
            throw new CaptainNotEligibleException(
                    "Captain must be OFFLINE to go online");
        }

        if (lastDropTime != null &&
                time.isBefore(lastDropTime)) {

            throw new CaptainNotEligibleException(
                    "Captain is not free yet");
        }

        moveTo(location);

        status = CaptainStatus.AVAILABLE;
    }

    public void goOffline() throws CaptainBusyException {

        if (status == CaptainStatus.ON_RIDE || onRide) {
            throw new CaptainBusyException(
                    "Captain cannot go offline during a ride");
        }

        if (status != CaptainStatus.AVAILABLE) {
            throw new CaptainBusyException(
                    "Captain is not available");
        }

        status = CaptainStatus.OFFLINE;
    }

    public void acceptRide(
            String rideId,
            java.time.LocalDateTime time)
            throws CaptainBusyException {

        if (status != CaptainStatus.AVAILABLE) {
            throw new CaptainBusyException(
                    "Captain is not available");
        }

        if (lastDropTime != null &&
                time.isBefore(lastDropTime)) {

            throw new CaptainBusyException(
                    "Captain has not finished previous ride");
        }

        status = CaptainStatus.ON_RIDE;
        onRide = true;

        recordAcceptance();
    }

    public void reachPickup(Location pickup) {

        if (status != CaptainStatus.ON_RIDE) {
            throw new IllegalStateException(
                    "Captain is not on a ride");
        }

        moveTo(pickup);
    }

    public void finishRide(
            Location destination,
            java.time.LocalDateTime time) {

        if (status != CaptainStatus.ON_RIDE) {
            throw new IllegalStateException(
                    "Captain is not on a ride");
        }

        moveTo(destination);

        lastDropTime = time;

        onRide = false;

        status = CaptainStatus.AVAILABLE;
    }

    public void addDues(Money amount) {

        duesOwed = duesOwed.plus(amount);
    }

    public void settleDues() {

        duesOwed = Money.ZERO;
    }

    public boolean isBlockedForCashRides() {

        return duesOwed.isGreaterThan(Money.of(500));
    }

    public boolean isFlagged() {

        return getRatingCount() >= 5 &&
                getAverageRating() < 4.0;
    }

    @Override
    public String getRole() {
        return "Captain";
    }

    @Override
    public String toString() {

        return super.toString()
                + ", Vehicle: " + vehicle.getType()
                + ", Status: " + status
                + ", Dues: " + duesOwed;
    }
}
