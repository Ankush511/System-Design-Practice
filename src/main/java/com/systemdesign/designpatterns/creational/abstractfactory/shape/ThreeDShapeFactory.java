package com.systemdesign.designpatterns.creational.abstractfactory.shape;

/**
 * Concrete factory for the 3D family.
 *
 * Produces only 3D products, so a client that uses this factory can never
 * accidentally mix a flat 2D shape with a solid 3D one.
 */
public class ThreeDShapeFactory implements ShapeFactory {
    @Override
    public RoundShape createRoundShape() {
        return new Sphere();
    }

    @Override
    public AngularShape createAngularShape() {
        return new Cube();
    }
}
