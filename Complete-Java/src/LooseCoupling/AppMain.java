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
public class AppMain {
    public static void main(String[] args) {
        UserService emailUserService = new UserService(new Email());
        emailUserService.welcomeUser("Prahlad", "prahlad@example.com");

        UserService smsUserService = new UserService(new SMS());
        smsUserService.sendOrderUpdate("9876543210", "ORD-101", "Shipped");
    }
}
