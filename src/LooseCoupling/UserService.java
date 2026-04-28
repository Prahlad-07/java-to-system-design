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
public class UserService {
    private final NotificationService notificationService;

    public UserService(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public void welcomeUser(String userName, String recipient) {
        notificationService.send(recipient, "Welcome " + userName + ". Your account is active.");
    }

    public void sendOrderUpdate(String recipient, String orderId, String status) {
        String message = "Order " + orderId + " is now " + status + " via " + notificationService.channelName();
        notificationService.send(recipient, message);
    }
}
