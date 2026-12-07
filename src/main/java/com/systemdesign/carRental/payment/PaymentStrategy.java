package com.systemdesign.carRental.payment;

import com.systemdesign.carRental.billing.Bill;

public interface PaymentStrategy {
    Payment processPayment(Bill bill, double paymentAmount);
}

