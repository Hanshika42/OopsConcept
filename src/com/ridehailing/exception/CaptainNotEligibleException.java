
package com.ridehailing.exception;

public class CaptainNotEligibleException extends RideHailingException {

    private static final long serialVersionUID = 1L;

    public CaptainNotEligibleException(String message) {
        super(message);
    }
}
