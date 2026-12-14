
package com.ridehailing.exception;

public class OutOfServiceAreaException extends RideHailingException {

    private static final long serialVersionUID = 1L;

    public OutOfServiceAreaException(String message) {
        super(message);
    }
}
