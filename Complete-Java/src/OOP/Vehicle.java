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
public class Vehicle {
    private final String brand;
    private int speed;

    public Vehicle(String brand, int speed) {
        if (speed < 0) {
            throw new IllegalArgumentException("Speed cannot be negative.");
        }
        this.brand = brand;
        this.speed = speed;
    }

    public String getBrand() {
        return brand;
    }

    public int getSpeed() {
        return speed;
    }

    public void accelerate(int increment) {
        if (increment <= 0) {
            throw new IllegalArgumentException("Increment must be positive.");
        }
        speed += increment;
    }

    public void displayInfo() {
        System.out.println("Brand: " + brand + ", speed: " + speed + " km/h");
    }
}
