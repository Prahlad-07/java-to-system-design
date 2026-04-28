/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package TightCoupling;

/*
 * Topic: Tight coupling in object design.
 * Important 1: Tight coupling is easy to write first, but hard to extend because classes depend on concrete implementations.
 * Important 2: Compare this package with LooseCoupling to understand why abstraction matters.
 */
public class UserService {
    private final NotificationService notificationService = new NotificationService();

    public void welcomeUser(String userName, String emailAddress) {
        String message = "Welcome " + userName + ". This class is tightly coupled to email only.";
        notificationService.sendEmail(emailAddress, message);
    }
}
