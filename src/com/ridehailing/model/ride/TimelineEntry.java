
package com.ridehailing.model.ride;

import java.time.LocalDateTime;
import java.util.Objects;

public final class TimelineEntry {

    private final LocalDateTime time;
    private final RideStatus status;
    private final String note;

    public TimelineEntry(
            LocalDateTime time,
            RideStatus status,
            String note) {

        this.time = Objects.requireNonNull(time);
        this.status = Objects.requireNonNull(status);

        if (note == null || note.isBlank()) {
            throw new IllegalArgumentException(
                    "Timeline note cannot be empty");
        }

        this.note = note;
    }

    public LocalDateTime getTime() {
        return time;
    }

    public RideStatus getStatus() {
        return status;
    }

    public String getNote() {
        return note;
    }

    @Override
    public String toString() {
        return time + " | " + status.getLabel()
                + " | " + note;
    }
}
