package org.example.car.rental;

import lombok.RequiredArgsConstructor;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Optional;

@RequiredArgsConstructor
public class CarRentalSystem {
    private final CarRepository carRepository;
    private final ReservationRepository reservationRepository;

    public Optional<Reservation> reserve(String type, LocalDateTime startDate, int days) {
        Duration duration = Duration.ofDays(days);

        return carRepository.findByType(type)
                .stream()
                .filter(car -> isAvailable(car, startDate, duration))
                .findFirst()
                .map(car -> new Reservation(car.id(), startDate, startDate.plus(duration)))
                .map(reservationRepository::save);
    }

    private boolean isAvailable(Car car, LocalDateTime startDate, Duration duration) {
        return reservationRepository.findByResourceId(car.id())
                .stream()
                .allMatch(r -> r.isAvailable(startDate, duration));
    }
}
