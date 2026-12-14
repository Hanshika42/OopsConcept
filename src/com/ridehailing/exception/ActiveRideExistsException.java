
package com.ridehailing.exception;

public class ActiveRideExistsException extends RideHailingException {

    private static final long serialVersionUID = 1L;

    public ActiveRideExistsException(String message) {
        super(message);
    }
}
