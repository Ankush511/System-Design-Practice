package com.systemdesign.carRental.payment;

import com.systemdesign.carRental.enums.PaymentMode;

import java.util.Date;
import java.util.UUID;

public class Payment {

    private final UUID paymentId;
    private final UUID billId;
    private final double amountPaid;
    private final PaymentMode paymentMode;
    private final Date paymentDate;

    public Payment(UUID paymentId,
                   UUID billId,
                   double amountPaid,
                   PaymentMode paymentMode,
                   Date paymentDate) {

        this.paymentId = paymentId;
        this.billId = billId;
        this.amountPaid = amountPaid;
        this.paymentMode = paymentMode;
        this.paymentDate = paymentDate;
    }

    public UUID getPaymentId() { return paymentId; }
    public UUID getBillId() { return billId; }
    public double getAmountPaid() { return amountPaid; }
    public PaymentMode getPaymentMode() { return paymentMode; }
    public Date getPaymentDate() { return paymentDate; }
}