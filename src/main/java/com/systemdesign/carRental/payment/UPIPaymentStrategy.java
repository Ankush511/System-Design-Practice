package com.systemdesign.carRental.payment;

import com.systemdesign.carRental.billing.Bill;
import com.systemdesign.carRental.enums.PaymentMode;

import java.util.Date;
import java.util.UUID;

public class UPIPaymentStrategy implements PaymentStrategy {

    @Override
    public Payment processPayment(Bill bill, double paymentAmount) {

        Payment payment = new Payment(UUID.randomUUID(),
                bill.getBillId(), paymentAmount,
                PaymentMode.UPI, new Date());


        //currently assumption is that payment amount is always equals to bill amount
        //no partial scenario
        bill.setBillPaid(true);

        return payment;
    }
}
