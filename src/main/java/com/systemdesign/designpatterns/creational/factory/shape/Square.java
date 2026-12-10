package com.systemdesign.designpatterns.creational.factory.shape;

/**
 * Concrete product.
 */
public class Square implements Shape {
    @Override
    public void draw() {
        System.out.println("Drawing a Square: [ ]");
    }
}
