package com.systemdesign.designpatterns.creational.abstractfactory.shape;

/**
 * Abstract product A.
 *
 * One of the two product "roles" in the family. Each family (2D, 3D) provides
 * its own round shape — a Circle for 2D, a Sphere for 3D.
 */
public interface RoundShape {
    void draw();
}
