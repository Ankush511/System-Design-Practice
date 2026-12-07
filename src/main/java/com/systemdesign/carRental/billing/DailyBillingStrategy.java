package com.systemdesign.carRental.billing;

import com.systemdesign.carRental.product.Vehicle;
import com.systemdesign.carRental.product.VehicleInventoryManager;
import com.systemdesign.carRental.reservation.Reservation;

import java.time.temporal.ChronoUnit;
import java.util.UUID;


public class DailyBillingStrategy implements BillingStrategy {

    VehicleInventoryManager vehicleInventoryManager;

    public DailyBillingStrategy(VehicleInventoryManager vehicleInventoryManager) {
        this.vehicleInventoryManager = vehicleInventoryManager;
    }

    @Override
    public Bill generateBill(Reservation reservation) {

        long days = ChronoUnit.DAYS.between(
                reservation.getDateBookedFrom(),
                reservation.getDateBookedTo()
        ) + 1;

        Vehicle vehicle = vehicleInventoryManager.getVehicle(reservation.getVehicleId()).get();
        double rate = vehicle.getDailyRentalCost();

        double total = days * rate;

        return new Bill(
                UUID.randomUUID(),
                reservation.getReservationId(),
                total
        );
    }
}