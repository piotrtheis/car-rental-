package org.example.car.rental

import spock.lang.Specification

import java.time.Duration
import java.time.LocalDateTime

class ReservationSpec extends Specification {

    def reservation = new Reservation("some-car", LocalDateTime.parse("2026-01-10T09:00"), LocalDateTime.parse("2026-01-15T09:00"))

    def "available when requested time is before"() {
        expect:
        reservation.isAvailable(LocalDateTime.parse("2026-01-01T09:00"), Duration.ofDays(3))
    }

    def "available when requested time is after"() {
        expect:
        reservation.isAvailable(LocalDateTime.parse("2026-01-15T09:00"), Duration.ofDays(3))
    }

    def "not available when requested time overlaps"() {
        expect:
        !reservation.isAvailable(LocalDateTime.parse("2026-01-12T09:00"), Duration.ofDays(3))
    }

    def "not available when requested time fully contains reservation"() {
        expect:
        !reservation.isAvailable(LocalDateTime.parse("2026-01-08T09:00"), Duration.ofDays(10))
    }
}
