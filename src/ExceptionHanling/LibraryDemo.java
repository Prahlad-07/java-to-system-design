/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package ExceptionHanling;

/*
 * Topic: Exception handling in Java.
 * Important 1: Understand try, catch, and finally because programs fail in real life and must recover cleanly.
 * Important 2: Custom exceptions make domain errors clearer than using generic exceptions everywhere.
 */
public class LibraryDemo {
    public static void main(String[] args) {
        Library library = new Library();

        try {
            library.borrowBook("Effective Java");
            library.returnBook("Effective Java");
            library.borrowBook("Design Patterns");
        } catch (BookUnavailableException exception) {
            System.out.println("Library issue: " + exception.getMessage());
        }

        library.printInventory();
    }
}
