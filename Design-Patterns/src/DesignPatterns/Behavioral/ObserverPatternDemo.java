/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package DesignPatterns.Behavioral;

/*
 * Topic: Observer Pattern.
 * Problem: Notify multiple dependent objects automatically when one subject changes state.
 * Core Entities: Subject, observer interface, and concrete observers.
 * Important 1: Observer is useful when one event should trigger updates in many places without tight coupling.
 * Important 2: In interviews, mention event-driven design, unsubscribing, and asynchronous notification as extensions.
 * Interview Focus: This pattern appears in notification systems, stock updates, and UI event flows.
 */
import java.util.ArrayList;
import java.util.List;

public class ObserverPatternDemo {
    public static void main(String[] args) {
        JobPortal jobPortal = new JobPortal();
        jobPortal.subscribe(new EmailSubscriber("prahlad@example.com"));
        jobPortal.subscribe(new EmailSubscriber("sonal@example.com"));

        jobPortal.publishJob("Java Backend Developer");
    }
}

interface Subscriber {
    void update(String jobTitle);
}

class EmailSubscriber implements Subscriber {
    private final String email;

    EmailSubscriber(String email) {
        this.email = email;
    }

    @Override
    public void update(String jobTitle) {
        System.out.println("Email sent to " + email + " for job: " + jobTitle);
    }
}

class JobPortal {
    private final List<Subscriber> subscribers = new ArrayList<>();

    public void subscribe(Subscriber subscriber) {
        subscribers.add(subscriber);
    }

    public void publishJob(String jobTitle) {
        System.out.println("New job posted: " + jobTitle);
        for (Subscriber subscriber : subscribers) {
            subscriber.update(jobTitle);
        }
    }
}
