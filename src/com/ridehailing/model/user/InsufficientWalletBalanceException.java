
package com.ridehailing.model.user;

import java.util.Objects;

import com.ridehailing.model.common.Money;
import com.ridehailing.exception.RideHailingException;

public class InsufficientWalletBalanceException
        extends RideHailingException {

    private static final long serialVersionUID = 1L;

    private final Money balance;
    private final Money required;

    public InsufficientWalletBalanceException(
            Money balance,
            Money required) {

        super("Insufficient wallet balance. Available: "
                + balance + ", Required: " + required);

        this.balance = Objects.requireNonNull(balance);
        this.required = Objects.requireNonNull(required);
    }

    public Money getBalance() {
        return balance;
    }

    public Money getRequired() {
        return required;
    }
}
