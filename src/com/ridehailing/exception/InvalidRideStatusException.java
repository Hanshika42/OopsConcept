
package com.ridehailing.exception;

public class InvalidRideStatusException extends RideHailingException {

    private static final long serialVersionUID = 1L;

    public InvalidRideStatusException(String message) {
        super(message);
    }
}
