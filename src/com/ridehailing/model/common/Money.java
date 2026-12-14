
package com.ridehailing.model.common;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.Objects;

public final class Money {

    private final BigDecimal amount;

    public static final Money ZERO =
            new Money(BigDecimal.ZERO);

    private Money(BigDecimal amount) {

        if (amount == null) {
            throw new IllegalArgumentException(
                    "Amount cannot be null");
        }

        if (amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "Money cannot be negative");
        }

        this.amount = amount.setScale(
                2, RoundingMode.HALF_UP);
    }

    // Factory method 1
    public static Money of(long amount) {
        return new Money(BigDecimal.valueOf(amount));
    }

    // Factory method 2
    public static Money of(String amount) {
        return new Money(new BigDecimal(amount));
    }

    // Factory method 3
    public static Money of(BigDecimal amount) {
        return new Money(amount);
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public Money plus(Money other) {
        return new Money(amount.add(other.amount));
    }

    public Money minus(Money other) {

        BigDecimal result = amount.subtract(other.amount);

        if (result.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "Insufficient amount");
        }

        return new Money(result);
    }

    public Money times(double multiplier) {

        if (!Double.isFinite(multiplier) || multiplier < 0) {
            throw new IllegalArgumentException(
                    "Invalid multiplier");
        }

        return new Money(
                amount.multiply(BigDecimal.valueOf(multiplier)));
    }

    public Money percent(int percentage) {

        if (percentage < 0) {
            throw new IllegalArgumentException(
                    "Percentage cannot be negative");
        }

        return new Money(
                amount.multiply(BigDecimal.valueOf(percentage))
                      .divide(BigDecimal.valueOf(100),
                              2, RoundingMode.HALF_UP));
    }

    public boolean isGreaterThan(Money other) {
        return amount.compareTo(other.amount) > 0;
    }

    public boolean isLessThan(Money other) {
        return amount.compareTo(other.amount) < 0;
    }

    public Money max(Money other) {
        return isGreaterThan(other) ? this : other;
    }

    public Money min(Money other) {
        return isLessThan(other) ? this : other;
    }

    public boolean isZero() {
        return amount.compareTo(BigDecimal.ZERO) == 0;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) return true;

        if (!(obj instanceof Money)) return false;

        Money other = (Money) obj;

        return amount.compareTo(other.amount) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(amount.stripTrailingZeros());
    }

    @Override
    public String toString() {

        NumberFormat formatter =
                NumberFormat.getCurrencyInstance(
                        new Locale("en", "IN"));

        return formatter.format(amount);
    }
}
