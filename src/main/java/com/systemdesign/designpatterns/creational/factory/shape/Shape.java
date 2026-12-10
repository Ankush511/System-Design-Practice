package com.systemdesign.designpatterns.creational.factory.shape;

/**
 * Product interface.
 *
 * The common type that every concrete shape implements and that every factory
 * returns. The client talks only to this interface, so it never depends on the
 * concrete Circle / Square / Rectangle classes.
 */
public interface Shape {
    void draw();
}
