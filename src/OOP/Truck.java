/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package OOP;

/*
 * Topic: Object-oriented programming in Java.
 * Important 1: Focus on encapsulation, inheritance, abstraction, constructors, and polymorphism one by one.
 * Important 2: The real goal is not theory only, but modeling data and behavior together in clean classes.
 */
public class Truck extends Vehicle {
    private final int loadCapacityKg;

    public Truck(String brand, int speed, int loadCapacityKg) {
        super(brand, speed);
        this.loadCapacityKg = loadCapacityKg;
    }

    @Override
    public void displayInfo() {
        System.out.println("Truck -> brand: " + getBrand() + ", speed: " + getSpeed() + " km/h, load: " + loadCapacityKg + " kg");
    }
}
