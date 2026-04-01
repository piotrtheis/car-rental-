package org.example.car.rental

import spock.lang.Specification

import java.time.LocalDateTime

class CarRentalSystemSpec extends Specification {

    def now = LocalDateTime.now()

    def carRepository = new CarRepository()
    def reservationRepository = new ReservationRepository()
    def rentalSystem = new CarRentalSystem(carRepository, reservationRepository)

    def setup() {
        2.times { carRepository.save(new Car("Sedan")) }
        2.times { carRepository.save(new Car("SUV")) }
        1.times { carRepository.save(new Car("VAN")) }
    }

    def "reservation succeeds when car of requested type is available"() {
        expect:
        rentalSystem.reserve("Sedan", now, 3).present
    }

    def "reservation fails when all cars of requested type are taken"() {
        given:
        2.times { rentalSystem.reserve("Sedan", now, 5) }

        expect:
        rentalSystem.reserve("Sedan", now, 1).empty
    }
}
