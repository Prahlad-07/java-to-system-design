/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package OOP.Interfaces;

/*
 * Topic: Interfaces and polymorphism.
 * Important 1: An interface defines a contract and allows one reference type to work with many implementations.
 * Important 2: This is a key design skill because it reduces dependency on concrete classes.
 */
public class SportsCar implements CarControl {
    @Override
    public void turnRight() {
        System.out.println("Sports Right");
    }

    @Override
    public void turnLeft() {
        System.out.println("Sports left");
    }

    @Override
    public void applyBrakes() {
        System.out.println("Sports car applies performance brakes");
    }
}
