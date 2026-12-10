package com.systemdesign.designpatterns.creational.factory.shape;

/**
 * Concrete creator. Knows how to build exactly one product: a Square.
 */
public class SquareFactory implements ShapeFactory {
    @Override
    public Shape createShape() {
        return new Square();
    }
}
