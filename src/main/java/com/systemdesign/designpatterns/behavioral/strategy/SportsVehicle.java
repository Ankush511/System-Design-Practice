package com.systemdesign.designpatterns.behavioral.strategy;

/** A performance vehicle — uses the sports driving strategy. */
public class SportsVehicle extends Vehicle {
    public SportsVehicle() {
        super(new SportsDriveStrategy());
    }
}
