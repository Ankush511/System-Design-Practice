package com.systemdesign.designpatterns.structural.decorator.pizza.topping;

import com.systemdesign.designpatterns.structural.decorator.pizza.base.BasePizza;

/**
 * Abstract decorator.
 *
 * The key trick of the pattern: it IS-A BasePizza (implements the interface)
 * and at the same time HAS-A BasePizza (the one it wraps). Every concrete
 * topping extends this, delegates to the wrapped pizza, then adds its own
 * contribution to the description and the cost.
 */
public abstract class ToppingDecorator implements BasePizza {

    protected final BasePizza basePizza;

    protected ToppingDecorator(BasePizza basePizza) {
        this.basePizza = basePizza;
    }
}
