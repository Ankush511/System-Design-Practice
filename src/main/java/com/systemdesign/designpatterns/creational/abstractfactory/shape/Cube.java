package com.systemdesign.designpatterns.creational.abstractfactory.shape;

/**
 * Concrete product: the angular shape of the 3D family.
 */
public class Cube implements AngularShape {
    @Override
    public void draw() {
        System.out.println("3D Cube: [[ ]]");
    }
}
