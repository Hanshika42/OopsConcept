
package com.ridehailing.exception;

public class PaymentPendingException extends RideHailingException {

    private static final long serialVersionUID = 1L;

    public PaymentPendingException(String message) {
        super(message);
    }
}
