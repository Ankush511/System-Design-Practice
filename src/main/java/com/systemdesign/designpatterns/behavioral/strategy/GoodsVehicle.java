package com.systemdesign.designpatterns.behavioral.strategy;

/** An ordinary cargo vehicle — uses the normal driving strategy. */
public class GoodsVehicle extends Vehicle {
    public GoodsVehicle() {
        super(new NormalDriveStrategy());
    }
}
