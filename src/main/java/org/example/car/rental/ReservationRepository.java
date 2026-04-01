package org.example.car.rental;

import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ReservationRepository {

    private final Map<String, Reservation> DB = new ConcurrentHashMap<>();

    public Reservation save(Reservation reservation) {
        DB.put(reservation.id(), reservation);
        return reservation;
    }

    public Collection<Reservation> findByResourceId(String resourceId) {
        return DB.values().stream()
                .filter(r -> r.resourceId().equals(resourceId))
                .toList();
    }
}
