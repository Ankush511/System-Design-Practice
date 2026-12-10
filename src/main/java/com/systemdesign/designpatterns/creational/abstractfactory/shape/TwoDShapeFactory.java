package com.systemdesign.designpatterns.creational.abstractfactory.shape;

/**
 * Concrete factory for the 2D family.
 *
 * Produces only 2D products, so the round and angular shapes it returns are
 * always compatible with each other (both flat).
 */
public class TwoDShapeFactory implements ShapeFactory {
    @Override
    public RoundShape createRoundShape() {
        return new Circle2D();
    }

    @Override
    public AngularShape createAngularShape() {
        return new Square2D();
    }
}
