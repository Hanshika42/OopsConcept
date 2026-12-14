
package com.ridehailing.exception;

public class CaptainBusyException extends RideHailingException {

    private static final long serialVersionUID = 1L;

    public CaptainBusyException(String message) {
        super(message);
    }
}
