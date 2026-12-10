package com.systemdesign.designpatterns.creational.abstractfactory.shape;

/**
 * Client.
 *
 * Demonstrates the Abstract Factory pattern. The client is given ONE factory
 * and uses it to build a whole family of related shapes. It depends only on
 * the abstract ShapeFactory / RoundShape / AngularShape types — never on
 * Circle2D, Sphere, Cube, etc.
 *
 * Factory Method vs Abstract Factory:
 *   - Factory Method creates ONE product (createShape()).
 *   - Abstract Factory creates a FAMILY of products that belong together
 *     (createRoundShape() + createAngularShape()), and a single concrete
 *     factory guarantees the pieces match — no mixing 2D with 3D.
 */
public class ShapeClient {

    public static void main(String[] args) {
        System.out.println("== 2D family ==");
        render(new TwoDShapeFactory());

        System.out.println("== 3D family ==");
        render(new ThreeDShapeFactory());
    }

    /**
     * Builds and draws a full family from whichever factory is supplied.
     * Switching 2D <-> 3D is a one-line change at the call site; this method
     * stays exactly the same.
     */
    private static void render(ShapeFactory factory) {
        RoundShape round = factory.createRoundShape();
        AngularShape angular = factory.createAngularShape();
        round.draw();
        angular.draw();
    }
}
