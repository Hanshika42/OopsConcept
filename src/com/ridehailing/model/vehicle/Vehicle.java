
package com.ridehailing.model.vehicle;

import java.util.Objects;

import com.ridehailing.model.common.Money;

public abstract class Vehicle {

    private final String registrationNumber;
    private final String model;
    private final String colour;

    // Constructor with default colour
    public Vehicle(String registrationNumber, String model) {
        this(registrationNumber, model, "White");
    }

    // Main constructor
    public Vehicle(
            String registrationNumber,
            String model,
            String colour) {

        if (registrationNumber == null ||
                !registrationNumber.matches(
                        "TN-\\d{2}-[A-Z]{1,2}-\\d{4}")) {

            throw new IllegalArgumentException(
                    "Invalid Tamil Nadu vehicle number");
        }

        if (model == null || model.isBlank()) {
            throw new IllegalArgumentException(
                    "Vehicle model cannot be empty");
        }

        if (colour == null || colour.isBlank()) {
            throw new IllegalArgumentException(
                    "Vehicle colour cannot be empty");
        }

        this.registrationNumber = registrationNumber;
        this.model = model;
        this.colour = colour;
    }

    // Getters
    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public String getModel() {
        return model;
    }

    public String getColour() {
        return colour;
    }

    // Abstract methods
    public abstract VehicleType getType();

    public abstract Money baseFare();

    public abstract Money perKmRate();

    public abstract Money perMinuteRate();

    public abstract Money minimumFare();

    public abstract int seatCapacity();

    public abstract double averageSpeedKmph();

    public abstract double peakSpeedKmph();

    // Runtime polymorphism
    public final Money calculateBaseFare(
            double distanceKm,
            long minutes) {

        if (!Double.isFinite(distanceKm) ||
                distanceKm < 0 || minutes < 0) {

            throw new IllegalArgumentException(
                    "Invalid distance or travel time");
        }

        Money distanceCharge =
                perKmRate().times(distanceKm);

        Money timeCharge =
                perMinuteRate().times(minutes);

        Money total = baseFare()
                .plus(distanceCharge)
                .plus(timeCharge);

        return total.max(minimumFare());
    }

    // Calculate travel time in minutes
    public final long travelMinutes(
            double distanceKm,
            boolean peakHour,
            boolean congestedZone) {

        if (!Double.isFinite(distanceKm) || distanceKm < 0) {
            throw new IllegalArgumentException(
                    "Invalid distance");
        }

        if (distanceKm == 0) {
            return 1;
        }

        double speed = peakHour
                ? peakSpeedKmph()
                : averageSpeedKmph();

        if (peakHour && congestedZone) {
            speed = speed * 0.60;
        }

        double hours = distanceKm / speed;

        long minutes = (long) Math.ceil(hours * 60);

        return Math.max(1, minutes);
    }

    @Override
    public final boolean equals(Object obj) {

        if (this == obj) return true;

        if (!(obj instanceof Vehicle)) return false;

        Vehicle other = (Vehicle) obj;

        return registrationNumber.equals(
                other.registrationNumber);
    }

    @Override
    public final int hashCode() {
        return Objects.hash(registrationNumber);
    }

    @Override
    public String toString() {

        return "Registration: " + registrationNumber
                + ", Model: " + model
                + ", Colour: " + colour
                + ", Type: " + getType();
    }
}
