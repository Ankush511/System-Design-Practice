package com.systemdesign.designpatterns.creational.factory.shape;

/**
 * Concrete product.
 */
public class Circle implements Shape {
    @Override
    public void draw() {
        System.out.println("Drawing a Circle: ( O )");
    }
}
