
package com.ridehailing.model.ride;

import java.time.LocalDateTime;
import java.util.Objects;

public final class RideRating {

    private final String rideId;
    private final String ratedByUserId;
    private final String ratedUserId;
    private final int stars;
    private final String feedback;
    private final LocalDateTime createdAt;

    public RideRating(
            String rideId,
            String ratedByUserId,
            String ratedUserId,
            int stars,
            String feedback) {

        if (rideId == null || rideId.isBlank()
                || ratedByUserId == null
                || ratedByUserId.isBlank()
                || ratedUserId == null
                || ratedUserId.isBlank()) {

            throw new IllegalArgumentException(
                    "Invalid rating details");
        }

        if (stars < 1 || stars > 5) {
            throw new IllegalArgumentException(
                    "Rating must be between 1 and 5");
        }

        this.rideId = rideId;
        this.ratedByUserId = ratedByUserId;
        this.ratedUserId = ratedUserId;
        this.stars = stars;
        this.feedback = feedback == null ? "" : feedback;
        this.createdAt = LocalDateTime.now();
    }

    public String getRideId() {
        return rideId;
    }

    public String getRatedByUserId() {
        return ratedByUserId;
    }

    public String getRatedUserId() {
        return ratedUserId;
    }

    public int getStars() {
        return stars;
    }

    public String getFeedback() {
        return feedback;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    @Override
    public String toString() {
        return stars + "/5 - " + feedback;
    }
}
