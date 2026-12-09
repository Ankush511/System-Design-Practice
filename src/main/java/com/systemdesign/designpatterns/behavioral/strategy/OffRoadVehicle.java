package com.systemdesign.designpatterns.behavioral.strategy;

/** An all-terrain vehicle — uses the rain / all-terrain driving strategy. */
public class OffRoadVehicle extends Vehicle {
    public OffRoadVehicle() {
        super(new RainDriveStrategy());
    }
}
