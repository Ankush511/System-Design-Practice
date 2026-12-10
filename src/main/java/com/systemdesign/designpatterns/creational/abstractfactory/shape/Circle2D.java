package com.systemdesign.designpatterns.creational.abstractfactory.shape;

/**
 * Concrete product: the round shape of the 2D family.
 */
public class Circle2D implements RoundShape {
    @Override
    public void draw() {
        System.out.println("2D Circle: ( O )");
    }
}
