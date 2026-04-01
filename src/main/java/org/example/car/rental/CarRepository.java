package org.example.car.rental;

import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class CarRepository {

    private final Map<String, Car> DB = new ConcurrentHashMap<>();

    public Car save(Car car) {
        DB.put(car.id(), car);
        return car;
    }

    public Collection<Car> findByType(String type) {
        return DB.values().stream()
                .filter(car -> car.type().equals(type))
                .toList();
    }
}
