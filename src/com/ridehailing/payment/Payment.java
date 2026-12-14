
package com.ridehailing.model.payment;

import java.time.LocalDateTime;
import java.util.Objects;

import com.ridehailing.model.common.Money;

public class Payment {

    private static int nextId = 5001;

    private final String paymentId;
    private final String rideId;
    private final Money amount;
    private final PaymentMethod paymentMethod;
    private final LocalDateTime createdAt;

    private PaymentStatus status;

    public Payment(
            String rideId,
            Money amount,
            PaymentMethod paymentMethod) {

        if (rideId == null || rideId.isBlank()) {
            throw new IllegalArgumentException(
                    "Invalid ride ID");
        }

        this.amount = Objects.requireNonNull(amount);
        this.paymentMethod =
                Objects.requireNonNull(paymentMethod);

        if (amount.isZero()) {
            throw new IllegalArgumentException(
                    "Payment amount must be positive");
        }

        this.paymentId = "PAY-" + nextId++;
        this.rideId = rideId;
        this.createdAt = LocalDateTime.now();
        this.status = PaymentStatus.INITIATED;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public String getRideId() {
        return rideId;
    }

    public Money getAmount() {
        return amount;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public void markSuccessful() {
        ensureInitiated();
        status = PaymentStatus.SUCCESS;
    }

    public void markFailed() {
        ensureInitiated();
        status = PaymentStatus.FAILED;
    }

    public void refund() {

        if (status != PaymentStatus.SUCCESS) {
            throw new IllegalStateException(
                    "Only successful payments can be refunded");
        }

        status = PaymentStatus.REFUNDED;
    }

    private void ensureInitiated() {

        if (status != PaymentStatus.INITIATED) {
            throw new IllegalStateException(
                    "Payment has already been processed");
        }
    }

    @Override
    public String toString() {

        return "Payment ID: " + paymentId
                + ", Ride ID: " + rideId
                + ", Amount: " + amount
                + ", Method: " + paymentMethod
                + ", Status: " + status;
    }
}
