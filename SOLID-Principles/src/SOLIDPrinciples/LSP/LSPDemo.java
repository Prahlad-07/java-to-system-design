/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package SOLIDPrinciples.LSP;

/*
 * Topic: Liskov Substitution Principle.
 * Problem: A subclass should be usable wherever its parent type is expected without breaking program behavior.
 * Core Entities: Bird contract and fly-capable implementations.
 * Important 1: A wrong inheritance hierarchy creates invalid overrides and surprising runtime behavior.
 * Important 2: LSP usually improves when the abstraction models only the behaviors all implementations can actually support.
 * Interview Focus: Interviewers often use bird/rectangle examples, but the real lesson is choosing the correct abstraction.
 */
public class LSPDemo {
    public static void main(String[] args) {
        FlyingBird sparrow = new Sparrow();
        FlyingBird eagle = new Eagle();

        sparrow.fly();
        eagle.fly();
    }
}

interface FlyingBird {
    void fly();
}

class Sparrow implements FlyingBird {
    @Override
    public void fly() {
        System.out.println("Sparrow flies short distances.");
    }
}

class Eagle implements FlyingBird {
    @Override
    public void fly() {
        System.out.println("Eagle flies at high altitude.");
    }
}
