
package com.ridehailing.model.ride;

import java.util.Objects;

import com.ridehailing.model.common.Money;
import com.ridehailing.model.vehicle.VehicleType;

public final class FareEstimate {

    private final VehicleType vehicleType;
    private final double distanceKm;
    private final long estimatedMinutes;
    private final double surgeMultiplier;
    private final Money estimatedFare;

    public FareEstimate(
            VehicleType vehicleType,
            double distanceKm,
            long estimatedMinutes,
            double surgeMultiplier,
            Money estimatedFare) {

        this.vehicleType = Objects.requireNonNull(
                vehicleType, "Vehicle type cannot be null");

        this.estimatedFare = Objects.requireNonNull(
                estimatedFare, "Estimated fare cannot be null");

        if (!Double.isFinite(distanceKm) || distanceKm <= 0) {
            throw new IllegalArgumentException(
                    "Distance must be positive");
        }

        if (estimatedMinutes <= 0) {
            throw new IllegalArgumentException(
                    "Estimated minutes must be positive");
        }

        if (!Double.isFinite(surgeMultiplier)
                || surgeMultiplier < 1.0
                || surgeMultiplier > 2.0) {

            throw new IllegalArgumentException(
                    "Surge multiplier must be between 1.0 and 2.0");
        }

        this.distanceKm = distanceKm;
        this.estimatedMinutes = estimatedMinutes;
        this.surgeMultiplier = surgeMultiplier;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public double getDistanceKm() {
        return distanceKm;
    }

    public long getEstimatedMinutes() {
        return estimatedMinutes;
    }

    public double getSurgeMultiplier() {
        return surgeMultiplier;
    }

    public Money getEstimatedFare() {
        return estimatedFare;
    }

    @Override
    public String toString() {

        return "\nVehicle: " + vehicleType
                + "\nDistance: " + distanceKm + " km"
                + "\nEstimated Time: " + estimatedMinutes
                + " minutes"
                + "\nSurge: " + surgeMultiplier + "x"
                + "\nEstimated Fare: " + estimatedFare;
    }
}
