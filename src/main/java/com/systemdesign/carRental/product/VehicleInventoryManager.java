package com.systemdesign.carRental.product;

import com.systemdesign.carRental.enums.VehicleStatus;
import com.systemdesign.carRental.enums.VehicleType;
import com.systemdesign.carRental.reservation.Reservation;
import com.systemdesign.carRental.reservation.ReservationRepository;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.Collectors;


public class VehicleInventoryManager {

    // vehicleId → Vehicle
    private final ConcurrentMap<Integer, Vehicle> vehicles = new ConcurrentHashMap<>();

    // vehicleId → list of reservation IDs (metadata index)
    private final ConcurrentMap<Integer, List<UUID>> vehicleBookingIds = new ConcurrentHashMap<>();

    // per-vehicle lock
    private final ConcurrentMap<Integer, ReentrantLock> vehicleLocks = new ConcurrentHashMap<>();

    @Setter
    private ReservationRepository reservationRepository;


    public void addVehicle(Vehicle vehicle) {
        vehicles.put(vehicle.getVehicleId(), vehicle);
    }

    public Optional<Vehicle> getVehicle(int vehicleId) {
        return Optional.ofNullable(vehicles.get(vehicleId));
    }

    private ReentrantLock lockForVehicle(int vehicleId) {
        vehicleLocks.putIfAbsent(vehicleId, new ReentrantLock());
        return vehicleLocks.get(vehicleId);
    }

    // ---------------- Availability Check ------------

    public boolean isAvailable(int vehicleId, LocalDate from, LocalDate to) {
        Vehicle vehicle = vehicles.get(vehicleId);

        if (vehicle == null) return false;
        if (vehicle.getVehicleStatus() == VehicleStatus.MAINTENANCE) return false;

        DateInterval requested = new DateInterval(from, to);

        List<UUID> reservationIDs = vehicleBookingIds.get(vehicleId);
        if(reservationIDs == null || reservationIDs.isEmpty()) {
            return true;
        }
        for (UUID reservationID : reservationIDs) {
            Reservation reservation = reservationRepository.findById(reservationID).get();
            LocalDate bookedFrom = reservation.getDateBookedFrom();
            LocalDate bookedTill = reservation.getDateBookedTo();
            DateInterval bookedInterval = new DateInterval(bookedFrom, bookedTill);
            if (bookedInterval.overlaps(requested)) {
                return false;
            }
        }

        return true;
    }

    // ---------------- Atomic Booking ----------------

    public boolean reserve(int vehicleId, UUID reservationId, LocalDate from, LocalDate to) {
        ReentrantLock lock = lockForVehicle(vehicleId);
        lock.lock();
        try {
            if (!isAvailable(vehicleId, from, to)) {
                return false;
            }

            vehicleBookingIds.putIfAbsent(vehicleId, new ArrayList<>());
            vehicleBookingIds.get(vehicleId).add(reservationId);

            vehicles.get(vehicleId).setVehicleStatus(VehicleStatus.BOOKED);

            return true;
        } finally {
            lock.unlock();
        }
    }

    // --------------- Atomic Release -----------------

    public void release(int vehicleId, UUID reservationId) {

        ReentrantLock lock = lockForVehicle(vehicleId);
        lock.lock();

        try {
            // remove reservation Id
            List<UUID> ids = vehicleBookingIds.get(vehicleId);
            if (ids != null) {
                ids.remove(reservationId);
            }

            // if no more bookings → available
            List<UUID> stillBooked = vehicleBookingIds.get(vehicleId);
            if (stillBooked == null || stillBooked.isEmpty()) {
                vehicles.get(vehicleId).setVehicleStatus(VehicleStatus.AVAILABLE);
            }

        } finally {
            lock.unlock();
        }
    }

    // --------------- Search --------------------------

    public List<Vehicle> getAvailableVehicles(
            VehicleType type,
            LocalDate from,
            LocalDate to
    ) {
        return vehicles.values()
                .stream()
                .filter(v -> v.getVehicleType() == type)
                .filter(v -> isAvailable(v.getVehicleId(), from, to))
                .collect(Collectors.toList());
    }
}

