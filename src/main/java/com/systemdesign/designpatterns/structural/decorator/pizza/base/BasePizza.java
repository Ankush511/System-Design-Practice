package com.systemdesign.designpatterns.structural.decorator.pizza.base;

/**
 * Component interface.
 *
 * The common type shared by plain pizzas AND decorated (topping-wrapped)
 * pizzas. Because a decorator is also a BasePizza, toppings can wrap pizzas
 * that are themselves already wrapped — that is what lets them stack.
 */
public interface BasePizza {
    String getDescription();
    double getCost();
}
