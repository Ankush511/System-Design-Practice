package com.systemdesign.designpatterns.creational.factory.shape;

/**
 * Concrete creator. Knows how to build exactly one product: a Circle.
 */
public class CircleFactory implements ShapeFactory {
    @Override
    public Shape createShape() {
        return new Circle();
    }
}
