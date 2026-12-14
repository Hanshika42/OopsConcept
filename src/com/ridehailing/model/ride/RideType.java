
package com.ridehailing.model.ride;

public enum RideType {

    INSTANT("Instant"),
    SCHEDULED("Scheduled");

    private final String displayName;

    RideType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
