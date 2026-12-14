
package com.ridehailing.service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Objects;

import com.ridehailing.model.common.Money;
import com.ridehailing.model.ride.Ride;
import com.ridehailing.model.ride.CancellationReason;
import com.ridehailing.model.user.Captain;
import com.ridehailing.model.user.Customer;

public class RideCancellationService {

    private static final int FREE_CANCELLATION_MINUTES = 3;

    public Money calculateCancellationFee(
            Ride ride,
            LocalDateTime cancellationTime,
            CancellationReason reason) {

        Objects.requireNonNull(ride);
        Objects.requireNonNull(cancellationTime);
        Objects.requireNonNull(reason);

        if (!ride.getStatus().canBeCancelled()) {
            throw new IllegalStateException(
                    "Ride cannot be cancelled");
        }

        long elapsed = Duration.between(
                ride.getRequestedAt(),
                cancellationTime).toMinutes();

        if (elapsed < 0) {
            throw new IllegalArgumentException(
                    "Invalid cancellation time");
        }

        if (reason == CancellationReason.NO_CAPTAIN_AVAILABLE
                || reason == CancellationReason.OTP_FAILED) {
            return Money.ZERO;
        }

        if (elapsed <= FREE_CANCELLATION_MINUTES) {
            return Money.ZERO;
        }

        return ride.getVehicle()
                .getType()
                .getLateCancelFee();
    }

    public void cancelRide(
            Ride ride,
            CancellationReason reason,
            LocalDateTime time) {

        Objects.requireNonNull(ride);
        Objects.requireNonNull(reason);
        Objects.requireNonNull(time);

        Money fee = calculateCancellationFee(
                ride, time, reason);

        ride.cancelRide(
                reason.name(),
                time);

        Customer customer = ride.getCustomer();
        Captain captain = ride.getCaptain();

        if (!fee.isZero()) {

            customer.addOutstandingFee(
                    new com.ridehailing.model.ride.OutstandingFee(
                            "Cancellation fee",
                            fee,
                            ride.getRideId(),
                            captain == null
                                    ? "SYSTEM"
                                    : captain.getId()));
        }
    }
}
