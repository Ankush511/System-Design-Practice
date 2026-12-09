package com.systemdesign.designpatterns.structural.decorator.pizza;

import com.systemdesign.designpatterns.structural.decorator.pizza.base.BasePizza;
import com.systemdesign.designpatterns.structural.decorator.pizza.base.FarmhousePizza;
import com.systemdesign.designpatterns.structural.decorator.pizza.base.PlainPizza;
import com.systemdesign.designpatterns.structural.decorator.pizza.topping.Corn;
import com.systemdesign.designpatterns.structural.decorator.pizza.topping.Mushroom;
import com.systemdesign.designpatterns.structural.decorator.pizza.topping.Paneer;

/**
 * Client.
 *
 * Builds pizzas by wrapping a base pizza in one or more topping decorators.
 * Each wrapper adds to the description and cost of the thing inside it, so the
 * final object reports the combined total — without any topping knowing about
 * the others.
 */
public class PizzaClient {

    public static void main(String[] args) {
        // Plain pizza, no toppings.
        BasePizza plain = new PlainPizza();
        print(plain);

        // Farmhouse + Mushroom.
        BasePizza farmhouseMushroom = new Mushroom(new FarmhousePizza());
        print(farmhouseMushroom);

        // Plain + Paneer + Corn + Mushroom (toppings stacked).
        BasePizza loaded = new Mushroom(new Corn(new Paneer(new PlainPizza())));
        print(loaded);

        // Same toppings can be applied to a different base with no new classes.
        BasePizza farmhouseLoaded = new Paneer(new Corn(new FarmhousePizza()));
        print(farmhouseLoaded);
    }

    private static void print(BasePizza pizza) {
        System.out.println(pizza.getDescription() + " => Rs." + pizza.getCost());
    }
}
