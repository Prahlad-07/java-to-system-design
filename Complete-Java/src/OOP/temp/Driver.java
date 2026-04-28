/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package OOP.temp;

/*
 * Topic: Extra polymorphism practice.
 * Important 1: Repetition is useful here because interfaces and implementations are easier to learn by small examples.
 * Important 2: Watch how the same method call behaves differently for different object types.
 */
import java.util.List;

public class Driver {
    public static void main(String[] args) {
        List<vehicle> vehicles = List.of(new car(), new bike(), new cycle());

        for (vehicle currentVehicle : vehicles) {
            System.out.println(currentVehicle.name() + " max speed: " + currentVehicle.maxSpeed() + " km/h");
            currentVehicle.drive();
        }
    }
}
