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
public class InheritanceDemo {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 80, 4);
        Truck truck = new Truck("Tata", 60, 5000);
        Cycle cycle = new Cycle("Atlas", 20, true);

        car.accelerate(10);
        truck.accelerate(5);

        car.displayInfo();
        car.honk();
        truck.displayInfo();
        cycle.displayInfo();
    }
}
