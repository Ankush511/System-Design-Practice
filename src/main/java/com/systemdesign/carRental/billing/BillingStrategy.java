package com.systemdesign.carRental.billing;

import com.systemdesign.carRental.reservation.Reservation;

public interface BillingStrategy {

    Bill generateBill(Reservation reservation);
}
