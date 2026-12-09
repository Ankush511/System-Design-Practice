package com.systemdesign.designpatterns.structural.decorator.pizza.base;

/** Concrete component: a richer pizza used as another starting point. */
public class FarmhousePizza implements BasePizza {

    @Override
    public String getDescription() {
        return "Farmhouse Pizza";
    }

    @Override
    public double getCost() {
        return 250.0;
    }
}
