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
record Motorcycle(String brand, int speed) {}

public class RecordDemo {
    public static void main(String[] args) {
        Motorcycle motorcycle = new Motorcycle("Pulsar", 120);
        System.out.println("Brand from record accessor: " + motorcycle.brand());
        System.out.println("Speed from record accessor: " + motorcycle.speed());
        System.out.println("Auto generated toString: " + motorcycle);
    }
}
