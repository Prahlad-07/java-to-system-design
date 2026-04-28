/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package DesignPatterns.Structural;

/*
 * Topic: Decorator Pattern.
 * Problem: Add responsibilities to an object dynamically without changing its core class.
 * Core Entities: Component interface, base implementation, and decorator wrappers.
 * Important 1: Decorator is useful when features should be combined flexibly at runtime.
 * Important 2: In interviews, compare decorator with inheritance and explain why composition is more flexible here.
 * Interview Focus: This pattern is a good test of composition-over-inheritance thinking.
 */
public class DecoratorPatternDemo {
    public static void main(String[] args) {
        Coffee coffee = new MilkDecorator(new SugarDecorator(new BasicCoffee()));
        System.out.println("Final order: " + coffee.description());
        System.out.println("Total cost: " + coffee.cost());
    }
}

interface Coffee {
    String description();

    double cost();
}

class BasicCoffee implements Coffee {
    @Override
    public String description() {
        return "Basic Coffee";
    }

    @Override
    public double cost() {
        return 50.0;
    }
}

abstract class CoffeeDecorator implements Coffee {
    protected final Coffee coffee;

    CoffeeDecorator(Coffee coffee) {
        this.coffee = coffee;
    }
}

class MilkDecorator extends CoffeeDecorator {
    MilkDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String description() {
        return coffee.description() + ", Milk";
    }

    @Override
    public double cost() {
        return coffee.cost() + 15.0;
    }
}

class SugarDecorator extends CoffeeDecorator {
    SugarDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String description() {
        return coffee.description() + ", Sugar";
    }

    @Override
    public double cost() {
        return coffee.cost() + 5.0;
    }
}
