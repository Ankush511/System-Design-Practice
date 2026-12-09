package com.systemdesign.designpatterns.structural.decorator.pizza.topping;

import com.systemdesign.designpatterns.structural.decorator.pizza.base.BasePizza;

/** Concrete decorator: adds mushroom on top of whatever pizza it wraps. */
public class Mushroom extends ToppingDecorator {

    public Mushroom(BasePizza basePizza) {
        super(basePizza);
    }

    @Override
    public String getDescription() {
        return basePizza.getDescription() + ", Mushroom";
    }

    @Override
    public double getCost() {
        return basePizza.getCost() + 30.0;
    }
}
