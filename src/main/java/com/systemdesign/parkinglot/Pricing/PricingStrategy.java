package com.systemdesign.parkinglot.Pricing;

import com.systemdesign.parkinglot.Ticket;

public interface PricingStrategy {

    double calculate(Ticket ticket);
}
