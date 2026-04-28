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
public class ObjDemo {
    public static void main(String[] args) {
        Constructor defaultCar = new Constructor();
        Constructor customCar = new Constructor("Honda", "Black", 120);

        defaultCar.drive();
        customCar.setSpeed(140);
        customCar.drive();

        System.out.println("Custom car brand: " + customCar.getBrand());
    }
}
