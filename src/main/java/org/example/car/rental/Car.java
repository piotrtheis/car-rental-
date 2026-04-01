package org.example.car.rental;

import java.util.UUID;

public record Car(String id, String type) {

    public Car(String type) {
        this(UUID.randomUUID().toString(), type);
    }
}
