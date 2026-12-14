
package com.ridehailing.exception;

public class NoCaptainAvailableException extends RideHailingException {

    private static final long serialVersionUID = 1L;

    public NoCaptainAvailableException(String message) {
        super(message);
    }
}
