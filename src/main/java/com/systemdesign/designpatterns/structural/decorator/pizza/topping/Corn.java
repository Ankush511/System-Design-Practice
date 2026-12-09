package com.systemdesign.designpatterns.structural.decorator.pizza.topping;

import com.systemdesign.designpatterns.structural.decorator.pizza.base.BasePizza;

/** Concrete decorator: adds corn on top of whatever pizza it wraps. */
public class Corn extends ToppingDecorator {

    public Corn(BasePizza basePizza) {
        super(basePizza);
    }

    @Override
    public String getDescription() {
        return basePizza.getDescription() + ", Corn";
    }

    @Override
    public double getCost() {
        return basePizza.getCost() + 25.0;
    }
}
