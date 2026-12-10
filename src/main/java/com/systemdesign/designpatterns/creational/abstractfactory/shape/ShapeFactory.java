package com.systemdesign.designpatterns.creational.abstractfactory.shape;

/**
 * Abstract factory.
 *
 * Declares one creation method per product ROLE in the family (a round shape
 * and an angular shape). A single concrete factory produces a whole, matching
 * set — that guarantee that the products go together is what separates Abstract
 * Factory from a plain Factory Method (which creates one product at a time).
 */
public interface ShapeFactory {
    RoundShape createRoundShape();
    AngularShape createAngularShape();
}
