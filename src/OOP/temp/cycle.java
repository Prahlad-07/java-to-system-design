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
public class cycle implements vehicle {
    @Override
    public String name() {
        return "Cycle";
    }

    @Override
    public void drive() {
        System.out.println("Cycle is eco-friendly and good for short distances.");
    }

    @Override
    public int maxSpeed() {
        return 25;
    }
}
