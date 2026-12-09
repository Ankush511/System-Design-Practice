package com.systemdesign.designpatterns.behavioral.strategy;

/** Default driving behavior, shared by ordinary vehicles. */
public class NormalDriveStrategy implements DriveStrategy {
    @Override
    public void drive() {
        System.out.println("Normal drive capability");
    }
}
