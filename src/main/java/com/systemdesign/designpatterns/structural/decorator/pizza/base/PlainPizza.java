package com.systemdesign.designpatterns.structural.decorator.pizza.base;

/** Concrete component: a basic pizza with no toppings. */
public class PlainPizza implements BasePizza {

    @Override
    public String getDescription() {
        return "Plain Pizza";
    }

    @Override
    public double getCost() {
        return 150.0;
    }
}
