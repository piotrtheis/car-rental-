package org.example.car.rental;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.UUID;

public record Reservation(String id, String resourceId, LocalDateTime startDateTime, LocalDateTime endDateTime) {

    public Reservation(String resourceId, LocalDateTime startDateTime, LocalDateTime endDateTime) {
        this(UUID.randomUUID().toString(), resourceId, startDateTime, endDateTime);
    }

    public boolean isAvailable(LocalDateTime start, Duration duration) {
        LocalDateTime end = start.plus(duration);
        return !this.startDateTime.isBefore(end) || !this.endDateTime.isAfter(start);
    }
}
