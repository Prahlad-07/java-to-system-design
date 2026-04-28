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
public class car implements vehicle {
    @Override
    public String name() {
        return "Car";
    }

    @Override
    public void drive() {
        System.out.println("Car moves comfortably on long routes.");
    }

    @Override
    public int maxSpeed() {
        return 180;
    }
}
