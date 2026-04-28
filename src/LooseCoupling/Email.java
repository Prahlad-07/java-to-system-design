/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package LooseCoupling;

/*
 * Topic: Loose coupling in object design.
 * Important 1: Depend on interfaces or abstractions so one class can work with multiple implementations.
 * Important 2: Loose coupling makes testing, extension, and maintenance easier in large systems.
 */
public class Email implements NotificationService {
    @Override
    public String channelName() {
        return "Email";
    }

    @Override
    public void send(String recipient, String message) {
        System.out.println("Sending EMAIL to " + recipient + ": " + message);
    }
}
