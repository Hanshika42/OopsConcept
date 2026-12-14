
package com.ridehailing.model.ride;

import java.util.Objects;

import com.ridehailing.model.common.Money;

public final class OutstandingFee {

    private final String description;
    private final Money amount;
    private final String originalRideId;
    private final String beneficiaryCaptainId;

    public OutstandingFee(
            String description,
            Money amount,
            String originalRideId,
            String beneficiaryCaptainId) {

        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException(
                    "Description cannot be empty");
        }

        this.amount = Objects.requireNonNull(amount);

        if (amount.isZero()) {
            throw new IllegalArgumentException(
                    "Fee must be positive");
        }

        this.description = description;
        this.originalRideId = Objects.requireNonNull(
                originalRideId);
        this.beneficiaryCaptainId = Objects.requireNonNull(
                beneficiaryCaptainId);
    }

    public String getDescription() {
        return description;
    }

    public Money getAmount() {
        return amount;
    }

    public String getOriginalRideId() {
        return originalRideId;
    }

    public String getBeneficiaryCaptainId() {
        return beneficiaryCaptainId;
    }

    @Override
    public String toString() {
        return description + ": " + amount;
    }
}
