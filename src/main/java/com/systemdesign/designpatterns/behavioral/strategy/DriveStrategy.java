package com.systemdesign.designpatterns.behavioral.strategy;

/**
 * Strategy interface.
 *
 * Captures the one behavior that varies between vehicles — how they drive —
 * as a pluggable algorithm. Each concrete strategy is an interchangeable
 * implementation that a Vehicle can be given at construction time.
 */
public interface DriveStrategy {
    void drive();
}
