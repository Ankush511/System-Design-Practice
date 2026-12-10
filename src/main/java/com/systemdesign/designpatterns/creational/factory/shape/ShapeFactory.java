package com.systemdesign.designpatterns.creational.factory.shape;

/**
 * Creator interface (the "factory method").
 *
 * Declares the factory method createShape() that returns a Shape, but leaves
 * the choice of WHICH concrete Shape to each implementing factory. This is the
 * heart of the Factory Method pattern: object creation is deferred to
 * subclasses/implementations instead of being hard-coded in the client.
 */
public interface ShapeFactory {
    Shape createShape();
}
