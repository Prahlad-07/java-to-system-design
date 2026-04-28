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
public class Car extends Vehicle {
    private final int doorCount;

    public Car(String brand, int speed, int doorCount) {
        super(brand, speed);
        this.doorCount = doorCount;
    }

    public void honk() {
        System.out.println(getBrand() + " car says: beep beep");
    }

    @Override
    public void displayInfo() {
        System.out.println("Car -> brand: " + getBrand() + ", speed: " + getSpeed() + " km/h, doors: " + doorCount);
    }
}
