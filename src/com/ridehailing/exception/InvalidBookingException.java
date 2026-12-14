
package com.ridehailing.exception;

public class InvalidBookingException extends RideHailingException {

    private static final long serialVersionUID = 1L;

    public InvalidBookingException(String message) {
        super(message);
    }
}
