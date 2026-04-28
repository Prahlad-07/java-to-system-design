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
public class AppMain {
    public static void main(String[] args) {
        UserService userService = new UserService();
        userService.welcomeUser("Prahlad", "prahlad@example.com");
    }
}
