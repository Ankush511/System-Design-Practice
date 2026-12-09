package com.systemdesign.designpatterns.structural.decorator.pizza.topping;

import com.systemdesign.designpatterns.structural.decorator.pizza.base.BasePizza;

/** Concrete decorator: adds paneer on top of whatever pizza it wraps. */
public class Paneer extends ToppingDecorator {

    public Paneer(BasePizza basePizza) {
        super(basePizza);
    }

    @Override
    public String getDescription() {
        return basePizza.getDescription() + ", Paneer";
    }

    @Override
    public double getCost() {
        return basePizza.getCost() + 40.0;
    }
}
