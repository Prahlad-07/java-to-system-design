/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package SOLIDPrinciples.DIP;

/*
 * Topic: Dependency Inversion Principle.
 * Problem: High-level classes should depend on abstractions, not directly on low-level concrete implementations.
 * Core Entities: MessageSender interface, EmailSender, SmsSender, and NotificationManager.
 * Important 1: DIP reduces tight coupling and makes testing or replacing low-level services much easier.
 * Important 2: This principle often appears in Java code through constructor injection and interfaces.
 * Interview Focus: This is one of the most practical SOLID principles for backend service design.
 */
public class DIPDemo {
    public static void main(String[] args) {
        NotificationManager emailManager = new NotificationManager(new EmailSender());
        emailManager.sendNotification("Interview scheduled by email.");

        NotificationManager smsManager = new NotificationManager(new SmsSender());
        smsManager.sendNotification("OTP sent by SMS.");
    }
}

interface MessageSender {
    void send(String message);
}

class EmailSender implements MessageSender {
    @Override
    public void send(String message) {
        System.out.println("EMAIL: " + message);
    }
}

class SmsSender implements MessageSender {
    @Override
    public void send(String message) {
        System.out.println("SMS: " + message);
    }
}

class NotificationManager {
    private final MessageSender messageSender;

    NotificationManager(MessageSender messageSender) {
        this.messageSender = messageSender;
    }

    public void sendNotification(String message) {
        messageSender.send(message);
    }
}
