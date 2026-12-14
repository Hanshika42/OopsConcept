
package com.ridehailing.service;

import java.util.*;
import java.util.stream.Collectors;

import com.ridehailing.model.common.Location;
import com.ridehailing.model.user.Captain;
import com.ridehailing.model.vehicle.VehicleType;

public class RideMatchingService {

    private static final double MAX_PICKUP_DISTANCE_KM = 10.0;

    public List<Captain> findEligibleCaptains(
            Collection<Captain> captains,
            VehicleType requestedType,
            Location pickup,
            int passengers) {

        Objects.requireNonNull(captains);
        Objects.requireNonNull(requestedType);
        Objects.requireNonNull(pickup);

        if (!requestedType.canCarry(passengers)) {
            throw new IllegalArgumentException(
                    "Vehicle cannot accommodate passengers");
        }

        return captains.stream()
                .filter(Objects::nonNull)
                .filter(c -> c.getStatus().canReceiveOffers())
                .filter(c -> !c.isOnRide())
                .filter(c -> c.getVehicle().getType()
                        == requestedType)
                .filter(c -> requestedType.canCarry(passengers))
                .filter(c -> c.getLocation().isWithinKm(
                        pickup, MAX_PICKUP_DISTANCE_KM))
                .filter(c -> c.getVehicle() != null)
                .sorted(Comparator.comparingDouble(
                        c -> c.getLocation().distanceTo(pickup)))
                .collect(Collectors.toList());
    }
}
