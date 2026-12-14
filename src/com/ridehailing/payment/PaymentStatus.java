
package com.ridehailing.model.payment;

public enum PaymentStatus {

    INITIATED("Initiated"),
    SUCCESS("Success"),
    FAILED("Failed"),
    REFUNDED("Refunded");

    private final String displayName;

    PaymentStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public boolean isSuccessful() {
        return this == SUCCESS;
    }

    public boolean isFinal() {
        return this == SUCCESS
                || this == FAILED
                || this == REFUNDED;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
