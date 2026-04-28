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
import java.io.Serializable;

public class ElectricCar implements CarControl, Serializable {
    @Override
    public void turnRight() {
        System.out.println("Electric Right");
    }

    @Override
    public void turnLeft() {
        System.out.println("Electric left");
    }

    @Override
    public void applyBrakes() {
        System.out.println("Electric car applies regenerative braking");
    }
}
