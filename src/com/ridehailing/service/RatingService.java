
package com.ridehailing.service;

import java.util.*;

import com.ridehailing.model.ride.RideRating;
import com.ridehailing.model.user.User;

public class RatingService {

    private final List<RideRating> ratings =
            new ArrayList<>();

    private final Set<String> ratingKeys =
            new HashSet<>();

    public void rateUser(
            User ratedUser,
            String rideId,
            String ratedByUserId,
            int stars,
            String feedback) {

        Objects.requireNonNull(ratedUser);

        String key = rideId + ":" + ratedByUserId;

        if (ratingKeys.contains(key)) {
            throw new IllegalStateException(
                    "User has already rated this ride");
        }

        RideRating rating = new RideRating(
                rideId,
                ratedByUserId,
                ratedUser.getId(),
                stars,
                feedback);

        ratings.add(rating);
        ratingKeys.add(key);

        ratedUser.receiveRating(rating.getStars());
    }

    public List<RideRating> getAllRatings() {
        return Collections.unmodifiableList(ratings);
    }

    public List<RideRating> getRatingsForUser(
            String userId) {

        return ratings.stream()
                .filter(r -> r.getRatedUserId().equals(userId))
                .toList();
    }

    public int getRatingCount() {
        return ratings.size();
    }
}
