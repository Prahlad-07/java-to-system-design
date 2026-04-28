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
public class Cycle extends Vehicle {
    private final boolean hasCarrier;

    public Cycle(String brand, int speed, boolean hasCarrier) {
        super(brand, speed);
        this.hasCarrier = hasCarrier;
    }

    @Override
    public void displayInfo() {
        System.out.println("Cycle -> brand: " + getBrand() + ", speed: " + getSpeed() + " km/h, carrier: " + hasCarrier);
    }
}
