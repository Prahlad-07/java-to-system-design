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
public class InterfacesDemo {
    public static void main(String[] args) {
        CarControl cityCar = new ElectricCar();
        CarControl raceCar = new SportsCar();

        cityCar.accelerate();
        cityCar.turnLeft();

        raceCar.accelerate();
        raceCar.turnRight();
        raceCar.applyBrakes();
    }
}
