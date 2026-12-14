
package com.ridehailing.exception;

public class RideHailingException extends Exception {

    private static final long serialVersionUID = 1L;

    public RideHailingException(String message) {
        super(message);
    }

    public RideHailingException(String message, Throwable cause) {
        super(message, cause);
    }
}
