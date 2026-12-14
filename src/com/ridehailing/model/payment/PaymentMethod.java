
package com.ridehailing.model.payment;

public enum PaymentMethod {

    UPI("UPI"),
    CASH("Cash"),
    WALLET("Wallet");

    private final String displayName;

    PaymentMethod(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
