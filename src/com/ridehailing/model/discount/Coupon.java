
package com.ridehailing.model.discount;

import java.time.LocalDateTime;
import java.util.Objects;

import com.ridehailing.model.common.Money;

public class Coupon {

    private final String code;
    private final DiscountType discountType;
    private final Money discountValue;
    private final Money maximumDiscount;
    private final Money minimumFare;
    private final LocalDateTime expiryTime;

    private CouponStatus status;

    public Coupon(
            String code,
            DiscountType discountType,
            Money discountValue,
            Money maximumDiscount,
            Money minimumFare,
            LocalDateTime expiryTime) {

        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException(
                    "Coupon code cannot be empty");
        }

        this.code = code.toUpperCase();
        this.discountType =
                Objects.requireNonNull(discountType);
        this.discountValue =
                Objects.requireNonNull(discountValue);
        this.maximumDiscount =
                Objects.requireNonNull(maximumDiscount);
        this.minimumFare =
                Objects.requireNonNull(minimumFare);
        this.expiryTime =
                Objects.requireNonNull(expiryTime);

        if (discountValue.isZero()) {
            throw new IllegalArgumentException(
                    "Discount must be positive");
        }

        if (discountType == DiscountType.PERCENTAGE
                && discountValue.isGreaterThan(Money.of(100))) {
            throw new IllegalArgumentException(
                    "Percentage discount cannot exceed 100");
        }

        this.status = CouponStatus.ACTIVE;
    }

    public String getCode() {
        return code;
    }

    public DiscountType getDiscountType() {
        return discountType;
    }

    public Money getDiscountValue() {
        return discountValue;
    }

    public Money getMaximumDiscount() {
        return maximumDiscount;
    }

    public Money getMinimumFare() {
        return minimumFare;
    }

    public LocalDateTime getExpiryTime() {
        return expiryTime;
    }

    public CouponStatus getStatus() {
        return status;
    }

    public boolean isValid(Money fare) {

        return status == CouponStatus.ACTIVE
                && LocalDateTime.now().isBefore(expiryTime)
                && !fare.isLessThan(minimumFare);
    }

    public Money calculateDiscount(Money fare) {

        if (!isValid(fare)) {
            return Money.ZERO;
        }

        Money discount;

        if (discountType == DiscountType.FLAT) {
            discount = discountValue;
        } else {
            discount = fare.percent(
                    discountValue.getAmount().intValue());
        }

        return discount.min(maximumDiscount).min(fare);
    }

    public void disable() {
        status = CouponStatus.DISABLED;
    }

    public void expire() {
        status = CouponStatus.EXPIRED;
    }

    @Override
    public String toString() {
        return code + " (" + discountType
                + ": " + discountValue + ")";
    }
}
