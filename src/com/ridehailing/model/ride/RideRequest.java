
package com.ridehailing.model.ride;

import java.time.LocalDateTime;
import java.util.Objects;

import com.ridehailing.model.common.Location;
import com.ridehailing.model.user.Customer;
import com.ridehailing.model.vehicle.VehicleType;
import com.ridehailing.model.payment.PaymentMethod;

public final class RideRequest {

    private final Customer customer;
    private final Location pickup;
    private final Location drop;
    private final VehicleType vehicleType;
    private final int passengers;
    private final PaymentMethod paymentMethod;
    private final String couponCode;
    private final LocalDateTime requestedTime;

    public RideRequest(
            Customer customer,
            Location pickup,
            Location drop,
            VehicleType vehicleType,
            int passengers,
            PaymentMethod paymentMethod,
            String couponCode,
            LocalDateTime requestedTime) {

        this.customer = Objects.requireNonNull(
                customer, "Customer cannot be null");

        this.pickup = Objects.requireNonNull(
                pickup, "Pickup cannot be null");

        this.drop = Objects.requireNonNull(
                drop, "Drop cannot be null");

        this.vehicleType = Objects.requireNonNull(
                vehicleType, "Vehicle type cannot be null");

        this.paymentMethod = Objects.requireNonNull(
                paymentMethod, "Payment method cannot be null");

        this.requestedTime = Objects.requireNonNull(
                requestedTime, "Requested time cannot be null");

        if (passengers <= 0) {
            throw new IllegalArgumentException(
                    "Passenger count must be positive");
        }

        if (!vehicleType.canCarry(passengers)) {
            throw new IllegalArgumentException(
                    "Vehicle cannot carry " + passengers
                            + " passengers");
        }

        if (pickup.equals(drop)) {
            throw new IllegalArgumentException(
                    "Pickup and drop cannot be the same");
        }

        if (couponCode != null && couponCode.isBlank()) {
            throw new IllegalArgumentException(
                    "Coupon code cannot be blank");
        }

        this.passengers = passengers;
        this.couponCode = couponCode == null
                ? null
                : couponCode.trim().toUpperCase();
    }

    public Customer getCustomer() {
        return customer;
    }

    public Location getPickup() {
        return pickup;
    }

    public Location getDrop() {
        return drop;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public int getPassengers() {
        return passengers;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public String getCouponCode() {
        return couponCode;
    }

    public LocalDateTime getRequestedTime() {
        return requestedTime;
    }

    @Override
    public String toString() {

        return "Ride Request"
                + "\nCustomer: " + customer.getName()
                + "\nPickup: " + pickup
                + "\nDrop: " + drop
                + "\nVehicle: " + vehicleType
                + "\nPassengers: " + passengers
                + "\nPayment: " + paymentMethod
                + "\nCoupon: " + couponCode
                + "\nRequested At: " + requestedTime;
    }
}
