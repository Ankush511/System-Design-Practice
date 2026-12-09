package com.systemdesign.designpatterns.behavioral.strategy;

/**
 * Context class.
 *
 * A Vehicle doesn't implement driving itself — it holds a DriveStrategy and
 * delegates to it. Subclasses pick which strategy to inject, and the behavior
 * can even be swapped at runtime via setDriveStrategy().
 */
public class Vehicle {

    private DriveStrategy driveStrategy;

    public Vehicle(DriveStrategy driveStrategy) {
        this.driveStrategy = driveStrategy;
    }

    public void drive() {
        driveStrategy.drive();
    }

    // Allows the strategy to be changed at runtime (e.g. weather changes).
    public void setDriveStrategy(DriveStrategy driveStrategy) {
        this.driveStrategy = driveStrategy;
    }
}
