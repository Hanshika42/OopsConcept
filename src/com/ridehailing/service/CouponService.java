
package com.ridehailing.service;

import java.util.*;

import com.ridehailing.model.common.Money;
import com.ridehailing.model.discount.Coupon;
import com.ridehailing.model.user.Customer;

public class CouponService {

    private final Map<String, Coupon> coupons =
            new HashMap<>();

    public void addCoupon(Coupon coupon) {

        Objects.requireNonNull(coupon);

        if (coupons.containsKey(coupon.getCode())) {
            throw new IllegalArgumentException(
                    "Coupon already exists");
        }

        coupons.put(coupon.getCode(), coupon);
    }

    public Coupon getCoupon(String code) {

        if (code == null || code.isBlank()) {
            return null;
        }

        return coupons.get(code.trim().toUpperCase());
    }

    public Money applyCoupon(
            String code,
            Money fare) {

        Coupon coupon = getCoupon(code);

        if (coupon == null) {
            throw new IllegalArgumentException(
                    "Invalid coupon code");
        }

        Money discount = coupon.calculateDiscount(fare);

        if (discount.isZero()) {
            throw new IllegalStateException(
                    "Coupon is expired, disabled or not applicable");
        }

        return discount;
    }

    public Money applyCoupon(
            Customer customer,
            String code,
            Money fare) {

        Objects.requireNonNull(customer);

        Coupon coupon = getCoupon(code);

        if (coupon == null) {
            throw new IllegalArgumentException(
                    "Invalid coupon code");
        }

        if (customer.hasUsedCoupon(coupon.getCode())) {
            throw new IllegalStateException(
                    "Customer has already used this coupon");
        }

        Money discount = coupon.calculateDiscount(fare);

        if (discount.isZero()) {
            throw new IllegalStateException(
                    "Coupon is not applicable");
        }

        customer.useCoupon(coupon.getCode());

        return discount;
    }

    public Collection<Coupon> getAllCoupons() {
        return Collections.unmodifiableCollection(
                coupons.values());
    }

    public void disableCoupon(String code) {

        Coupon coupon = getCoupon(code);

        if (coupon == null) {
            throw new IllegalArgumentException(
                    "Coupon not found");
        }

        coupon.disable();
    }
}
