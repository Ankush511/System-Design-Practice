package com.systemdesign.carRental.billing;

import java.util.UUID;

public class Bill {

    private UUID billId;
    private UUID reservationId;
    private double totalBillAmount;
    private boolean billPaid;

    public Bill(UUID billId, UUID reservationId, double totalBillAmount) {
        this.billId = billId;
        this.reservationId = reservationId;
        this.totalBillAmount = totalBillAmount;
        this.billPaid = false;
    }

    // ----------------- Getters / Setters -----------------

    public UUID getBillId() {
        return billId;
    }

    public UUID getReservationId() {
        return reservationId;
    }

    public double getTotalBillAmount() {
        return totalBillAmount;
    }

    public boolean isBillPaid() {
        return billPaid;
    }

    public void setBillPaid(boolean billPaid) {
        this.billPaid = billPaid;
    }
}