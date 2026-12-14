
package com.ridehailing.model.user;

import java.util.*;

import com.ridehailing.model.common.Location;
import com.ridehailing.model.common.Money;
import com.ridehailing.model.ride.OutstandingFee;
import com.ridehailing.model.ride.Ride;

public class Customer extends User {

    private static int nextId = 1001;

    private final String upiId;

    private Money walletBalance = Money.ZERO;

    private final List<Ride> rideHistory =
            new ArrayList<>();

    private final List<OutstandingFee> outstandingFees =
            new ArrayList<>();

    private final Set<String> usedCoupons =
            new HashSet<>();

    public Customer(
            String name,
            String phone,
            Location location,
            String upiId) {

        super(
                "CUS-" + nextId++,
                name,
                phone,
                location);

        if (upiId == null || !upiId.contains("@")) {
            throw new IllegalArgumentException(
                    "Invalid UPI ID");
        }

        this.upiId = upiId;
    }

    public String getUpiId() {
        return upiId;
    }

    public Money getWalletBalance() {
        return walletBalance;
    }

    public void topUpWallet(Money amount) {

        Objects.requireNonNull(amount);

        if (amount.isZero() ||
                amount.isGreaterThan(Money.of(10000))) {

            throw new IllegalArgumentException(
                    "Top-up must be positive and at most ₹10,000");
        }

        walletBalance = walletBalance.plus(amount);
    }

    public void debitWallet(Money amount)
            throws InsufficientWalletBalanceException {

        Objects.requireNonNull(amount);

        if (amount.isGreaterThan(walletBalance)) {

            throw new InsufficientWalletBalanceException(
                    walletBalance, amount);
        }

        walletBalance = walletBalance.minus(amount);
    }

    public List<Ride> getRideHistory() {
        return Collections.unmodifiableList(rideHistory);
    }

    public void addRideToHistory(Ride ride) {
        rideHistory.add(Objects.requireNonNull(ride));
    }

    public List<OutstandingFee> getOutstandingFees() {
        return Collections.unmodifiableList(outstandingFees);
    }

    public void addOutstandingFee(OutstandingFee fee) {
        outstandingFees.add(Objects.requireNonNull(fee));
    }

    public Money getOutstandingFeeTotal() {

        Money total = Money.ZERO;

        for (OutstandingFee fee : outstandingFees) {
            total = total.plus(fee.getAmount());
        }

        return total;
    }

    public List<OutstandingFee> collectOutstandingFees() {

        List<OutstandingFee> result =
                List.copyOf(outstandingFees);

        outstandingFees.clear();

        return result;
    }

    public boolean hasUsedCoupon(String coupon) {
        return usedCoupons.contains(coupon);
    }

    public void useCoupon(String coupon) {

        if (coupon == null || coupon.isBlank()) {
            throw new IllegalArgumentException(
                    "Invalid coupon");
        }

        if (!usedCoupons.add(coupon)) {
            throw new IllegalStateException(
                    "Coupon already used");
        }
    }

    @Override
    public String getRole() {
        return "Customer";
    }

    @Override
    public String toString() {
        return super.toString()
                + ", UPI: " + upiId
                + ", Wallet: " + walletBalance;
    }
}
