package com.mycompany.mavenproject1.design_patterns;

interface Dish {
    void prepare();
    void serve();
}

class Pizza implements Dish{
    @Override
    public void prepare() {
        System.out.println("Preparing Pizza.....");
    }

    @Override
    public void serve() {
        System.out.println("Serving Pizza.......");
    }
}

class Burger implements Dish {
    @Override
    public void serve() {
        System.out.println("Serving Burger.......");
    }

    @Override
    public void prepare() {
        System.out.println("Preparing Burger......");
    }
}

interface DishFactory{
    Dish createDish();
}

class PizzaFactory implements DishFactory{
    @Override
    public Dish createDish() {
        return new Pizza();
    }
}

class BurgerFactory implements DishFactory{
    @Override
    public Dish createDish() {
        return new Burger();
    }
}

public class FactoryDP {
    public static void main(String[] args) {
        DishFactory burgerFactory = new BurgerFactory();
        Dish burger = burgerFactory.createDish();
        burger.prepare();
        burger.serve();

        DishFactory pizzaFactory = new PizzaFactory();
        Dish pizza = pizzaFactory.createDish();
        pizza.prepare();
        pizza.serve();
    }
}
