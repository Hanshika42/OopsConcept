
package com.ridehailing.service;

import java.util.Objects;

import com.ridehailing.model.common.Money;
import com.ridehailing.model.payment.Payment;
import com.ridehailing.model.payment.PaymentMethod;
import com.ridehailing.model.user.Customer;
import com.ridehailing.model.user.InsufficientWalletBalanceException;

public class PaymentService {

    public Payment processPayment(
            Customer customer,
            String rideId,
            Money amount,
            PaymentMethod method)
            throws InsufficientWalletBalanceException {

        Objects.requireNonNull(customer);
        Objects.requireNonNull(amount);
        Objects.requireNonNull(method);

        Payment payment = new Payment(
                rideId,
                amount,
                method);

        try {
            switch (method) {

                case WALLET:
                    customer.debitWallet(amount);
                    break;

                case UPI:
                    if (customer.getUpiId() == null) {
                        throw new IllegalStateException(
                                "Customer has no UPI ID");
                    }
                    break;

                case CASH:
                    break;

                default:
                    throw new IllegalArgumentException(
                            "Unsupported payment method");
            }

            payment.markSuccessful();

        } catch (InsufficientWalletBalanceException e) {
            payment.markFailed();
            throw e;

        } catch (RuntimeException e) {
            payment.markFailed();
            throw e;
        }

        return payment;
    }
}
