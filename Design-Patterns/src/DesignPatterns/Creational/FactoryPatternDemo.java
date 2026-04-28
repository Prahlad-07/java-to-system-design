/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package DesignPatterns.Creational;

/*
 * Topic: Factory Pattern.
 * Problem: Create related objects without forcing client code to instantiate concrete classes directly.
 * Core Entities: Product interface, concrete implementations, and factory class.
 * Important 1: Factory removes object creation decisions from client code and improves extensibility.
 * Important 2: In interviews, explain how adding a new implementation affects only the factory and the new class.
 * Interview Focus: This pattern appears often when interviewers want to test abstraction and object creation design.
 */
public class FactoryPatternDemo {
    public static void main(String[] args) {
        NotificationChannel emailChannel = NotificationFactory.create("EMAIL");
        NotificationChannel smsChannel = NotificationFactory.create("SMS");

        emailChannel.send("Welcome by email");
        smsChannel.send("OTP by SMS");
    }
}

interface NotificationChannel {
    void send(String message);
}

class EmailChannel implements NotificationChannel {
    @Override
    public void send(String message) {
        System.out.println("EMAIL: " + message);
    }
}

class SmsChannel implements NotificationChannel {
    @Override
    public void send(String message) {
        System.out.println("SMS: " + message);
    }
}

final class NotificationFactory {
    private NotificationFactory() {
    }

    public static NotificationChannel create(String type) {
        return switch (type.toUpperCase()) {
            case "EMAIL" -> new EmailChannel();
            case "SMS" -> new SmsChannel();
            default -> throw new IllegalArgumentException("Unsupported channel type: " + type);
        };
    }
}
