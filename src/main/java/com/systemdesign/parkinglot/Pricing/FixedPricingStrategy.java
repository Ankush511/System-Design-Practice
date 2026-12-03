package com.systemdesign.parkinglot.Pricing;

import com.systemdesign.parkinglot.Ticket;

public class FixedPricingStrategy implements PricingStrategy {

    @Override
    public double calculate(Ticket ticket) {
        return 100;
    }
}
