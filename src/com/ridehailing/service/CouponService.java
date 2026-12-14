
package com.ridehailing.service;

import java.util.*;

import com.ridehailing.model.common.Money;
import com.ridehailing.model.discount.Coupon;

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

        if (code == null) {
            return null;
        }

        return coupons.get(code.toUpperCase());
    }

    public Money applyCoupon(
            String code,
            Money fare) {

        Coupon coupon = getCoupon(code);

        if (coupon == null) {
            throw new IllegalArgumentException(
                    "Invalid coupon code");
        }

        return coupon.calculateDiscount(fare);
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
