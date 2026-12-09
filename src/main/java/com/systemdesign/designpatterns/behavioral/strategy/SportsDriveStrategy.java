package com.systemdesign.designpatterns.behavioral.strategy;

/** High-performance driving behavior. */
public class SportsDriveStrategy implements DriveStrategy {
    @Override
    public void drive() {
        System.out.println("Sports drive capability");
    }
}
