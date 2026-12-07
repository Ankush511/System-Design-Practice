package com.systemdesign.carRental;

import com.systemdesign.carRental.billing.Bill;
import com.systemdesign.carRental.billing.BillManager;
import com.systemdesign.carRental.billing.BillingStrategy;
import com.systemdesign.carRental.billing.DailyBillingStrategy;
import com.systemdesign.carRental.enums.ReservationType;
import com.systemdesign.carRental.enums.VehicleType;
import com.systemdesign.carRental.payment.Payment;
import com.systemdesign.carRental.payment.PaymentManager;
import com.systemdesign.carRental.payment.PaymentStrategy;
import com.systemdesign.carRental.payment.UPIPaymentStrategy;
import com.systemdesign.carRental.product.Vehicle;
import com.systemdesign.carRental.product.VehicleInventoryManager;
import com.systemdesign.carRental.reservation.Reservation;
import com.systemdesign.carRental.reservation.ReservationManager;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public class Store {

    private final int storeId;
    private final Location storeLocation;
    private final VehicleInventoryManager inventory;
    private final ReservationManager reservationManager;

    private final BillManager billManager;
    private final PaymentManager paymentManager;

    public Store(int storeId, Location location) {

        this.storeId = storeId;
        this.storeLocation = location;
        this.inventory = new VehicleInventoryManager();
        this.billManager = new BillManager(new DailyBillingStrategy(inventory)); //default
        this.paymentManager = new PaymentManager(new UPIPaymentStrategy()); //default
        this.reservationManager = new ReservationManager(inventory);
    }

    // ----------------- Search Vehicles --------------------

    public List<Vehicle> getVehicles(VehicleType type, LocalDate from, LocalDate to) {
        return inventory.getAvailableVehicles(type, from, to);
    }

    // ----------------- Create Reservation -----------------
    public Reservation createReservation(int vehicleId, User user, LocalDate from, LocalDate to,
                                         ReservationType type) throws Exception {
        return reservationManager.createReservation(vehicleId, user, from, to, type);
    }

    // ----------------- Update Reservation -----------------

    public void cancelReservation(UUID reservationId) {
        reservationManager.cancelReservation(reservationId);
    }

    public void startTrip(UUID reservationId) {
        reservationManager.startTrip(reservationId);
    }

    public void submitVehicle(UUID reservationId) {
        reservationManager.submitVehicle(reservationId);
    }

    // ----------------- Billing & Payment ------------------

    public Bill generateBill(UUID reservationId, BillingStrategy billingStrategy) {
        Reservation r = reservationManager.findByID(reservationId)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));

        billManager.setBillingStrategy(billingStrategy);
        return billManager.generateBill(r);
    }

    public Payment makePayment(Bill bill, PaymentStrategy paymentStrategy, double paymentAmount) {

        paymentManager.setPaymentStrategy(paymentStrategy);
        Payment payment = paymentManager.makePayment(bill, paymentAmount);

        if (!bill.isBillPaid()) {
            throw new RuntimeException("Payment failed");
        }

        // NOW we can safely remove the reservation from the repo
        reservationManager.remove(bill.getReservationId());
        return payment;
    }


    public VehicleInventoryManager getInventory() {
        return inventory;
    }

    public int getStoreId() {
        return storeId;
    }
}

