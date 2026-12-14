
package com.ridehailing.exception;

public class InvalidOtpException extends RideHailingException {

    private static final long serialVersionUID = 1L;

    private final int attemptsLeft;

    public InvalidOtpException(int attemptsLeft) {

        super("Invalid OTP. Attempts remaining: " + attemptsLeft);

        if (attemptsLeft < 0 || attemptsLeft > 2) {
            throw new IllegalArgumentException(
                    "Invalid attempts remaining");
        }

        this.attemptsLeft = attemptsLeft;
    }

    public int getAttemptsLeft() {
        return attemptsLeft;
    }
}
