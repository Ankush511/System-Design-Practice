package com.systemdesign.designpatterns.creational.factory.shape;

/**
 * Client.
 *
 * Demonstrates the Factory Method pattern. The client is handed a ShapeFactory
 * and asks it for a Shape — it never calls "new Circle()" / "new Square()"
 * itself. Swapping which factory is passed in changes which product is built,
 * with no change to the drawing code below.
 *
 * Why not just "new Circle()"? Because the decision of what to create is now a
 * pluggable object. You can choose the factory at runtime (config, user input,
 * a registry) and add a new shape by adding one product + one factory, without
 * touching this client — that is the Open/Closed principle in action.
 */
public class ShapeClient {

    public static void main(String[] args) {
        // Each factory produces its own kind of shape.
        drawShapeFrom(new CircleFactory());
        drawShapeFrom(new SquareFactory());
        drawShapeFrom(new RectangleFactory());

        System.out.println("----");

        // The factory can be selected at runtime without the client knowing
        // the concrete Shape class it will get back.
        String requested = "circle";
        ShapeFactory factory = factoryFor(requested);
        Shape shape = factory.createShape();
        shape.draw();
    }

    /** Works against the ShapeFactory abstraction, not any concrete factory. */
    private static void drawShapeFrom(ShapeFactory factory) {
        Shape shape = factory.createShape();
        shape.draw();
    }

    /** A tiny registry that maps a request to the matching factory. */
    private static ShapeFactory factoryFor(String type) {
        switch (type.toLowerCase()) {
            case "circle":
                return new CircleFactory();
            case "square":
                return new SquareFactory();
            case "rectangle":
                return new RectangleFactory();
            default:
                throw new IllegalArgumentException("Unknown shape: " + type);
        }
    }
}
