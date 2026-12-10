package com.systemdesign.designpatterns.creational.abstractfactory.shape;

/**
 * Concrete product: the round shape of the 3D family.
 */
public class Sphere implements RoundShape {
    @Override
    public void draw() {
        System.out.println("3D Sphere: (( O ))");
    }
}
