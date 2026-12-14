
package com.ridehailing.service;

import java.util.Objects;

import com.ridehailing.model.common.Location;
import com.ridehailing.model.common.Money;
import com.ridehailing.model.vehicle.Vehicle;

public class FareCalculator {

    public Money calculateFare(
            Vehicle vehicle,
            Location pickup,
            Location destination,
            boolean peakHour,
            boolean congestedZone) {

        Objects.requireNonNull(vehicle);
        Objects.requireNonNull(pickup);
        Objects.requireNonNull(destination);

        double distance = pickup.distanceTo(destination);

        long minutes = vehicle.travelMinutes(
                distance,
                peakHour,
                congestedZone);

        return vehicle.calculateBaseFare(
                distance,
                minutes);
    }

    public double calculateDistance(
            Location pickup,
            Location destination) {

        Objects.requireNonNull(pickup);
        Objects.requireNonNull(destination);

        return pickup.distanceTo(destination);
    }

    public long estimateTravelTime(
            Vehicle vehicle,
            Location pickup,
            Location destination,
            boolean peakHour,
            boolean congestedZone) {

        Objects.requireNonNull(vehicle);

        double distance = pickup.distanceTo(destination);

        return vehicle.travelMinutes(
                distance,
                peakHour,
                congestedZone);
    }
}
