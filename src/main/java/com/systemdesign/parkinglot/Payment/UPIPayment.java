package com.systemdesign.parkinglot.Payment;

public class UPIPayment implements Payment{
    
    @Override
    public boolean pay(double amount) {
        System.out.println("UPI amount paid: " + amount);
        return true;
    }
}
