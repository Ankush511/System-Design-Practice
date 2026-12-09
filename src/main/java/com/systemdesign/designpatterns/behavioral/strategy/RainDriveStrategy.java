package com.systemdesign.designpatterns.behavioral.strategy;

/** Driving behavior tuned for wet / off-road conditions. */
public class RainDriveStrategy implements DriveStrategy {
    @Override
    public void drive() {
        System.out.println("Rain / all-terrain drive capability");
    }
}
