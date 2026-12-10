package com.systemdesign.designpatterns.creational.abstractfactory.shape;

/**
 * Concrete product: the angular shape of the 2D family.
 */
public class Square2D implements AngularShape {
    @Override
    public void draw() {
        System.out.println("2D Square: [ ]");
    }
}
