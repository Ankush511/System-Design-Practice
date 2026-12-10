package com.systemdesign.designpatterns.creational.abstractfactory.shape;

/**
 * Abstract product B.
 *
 * The second product "role" in the family. Each family provides its own
 * angular shape — a Square for 2D, a Cube for 3D.
 */
public interface AngularShape {
    void draw();
}
