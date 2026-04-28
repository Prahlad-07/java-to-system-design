/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package SOLIDPrinciples.ISP;

/*
 * Topic: Interface Segregation Principle.
 * Problem: Clients should not be forced to depend on methods they do not use, so large interfaces should be split.
 * Core Entities: Workable interface, Eatable interface, HumanWorker, and RobotWorker.
 * Important 1: A fat interface leads to meaningless methods or unsupported operations in some implementations.
 * Important 2: Small focused interfaces make code easier to understand and easier to substitute.
 * Interview Focus: This principle is usually explained by splitting one big worker interface into smaller contracts.
 */
public class ISPDemo {
    public static void main(String[] args) {
        Workable robot = new RobotWorker();
        Workable human = new HumanWorker();
        Eatable eatingHuman = new HumanWorker();

        robot.work();
        human.work();
        eatingHuman.eat();
    }
}

interface Workable {
    void work();
}

interface Eatable {
    void eat();
}

class HumanWorker implements Workable, Eatable {
    @Override
    public void work() {
        System.out.println("Human works on the assigned task.");
    }

    @Override
    public void eat() {
        System.out.println("Human takes a lunch break.");
    }
}

class RobotWorker implements Workable {
    @Override
    public void work() {
        System.out.println("Robot works continuously on repetitive tasks.");
    }
}
