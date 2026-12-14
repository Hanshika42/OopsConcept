
package com.ridehailing.service;

import java.util.Objects;

import com.ridehailing.model.ride.RideRating;
import com.ridehailing.model.user.User;

public class RatingService {

    public void rateUser(
            User ratedUser,
            String rideId,
            String ratedByUserId,
            int stars,
            String feedback) {

        Objects.requireNonNull(ratedUser);

        RideRating rating = new RideRating(
                rideId,
                ratedByUserId,
                ratedUser.getId(),
                stars,
                feedback);

        ratedUser.receiveRating(rating.getStars());
    }
}
