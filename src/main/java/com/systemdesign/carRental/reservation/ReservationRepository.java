package com.systemdesign.carRental.reservation;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class ReservationRepository {

    // reservationId → Reservation
    private final Map<UUID, Reservation> reservations;

    public ReservationRepository() {
        this.reservations = new ConcurrentHashMap<>();
    }

    // Save or update reservation
    public void save(Reservation reservation) {
        reservations.put(reservation.getReservationId(), reservation);
    }

    // Lookup reservation by ID
    public Optional<Reservation> findById(UUID reservationId) {
        return Optional.ofNullable(reservations.get(reservationId));
    }

    // Delete reservation from repository
    public void remove(UUID reservationId) {
        reservations.remove(reservationId);
    }

    // Return all reservations (for reporting/debug)
    public Map<UUID, Reservation> getAll() {
        return reservations;
    }
}