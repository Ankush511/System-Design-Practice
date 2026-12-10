package com.systemdesign.designpatterns.creational.factory.shape;

/**
 * Concrete creator. Knows how to build exactly one product: a Rectangle.
 */
public class RectangleFactory implements ShapeFactory {
    @Override
    public Shape createShape() {
        return new Rectangle();
    }
}
