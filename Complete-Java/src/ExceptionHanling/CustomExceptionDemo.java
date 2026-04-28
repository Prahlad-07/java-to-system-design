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
class BookUnavailableException extends Exception {
    public BookUnavailableException(String msg) {
        super(msg);
    }
}

public class CustomExceptionDemo {
    public static void main(String[] args) {
        Library library = new Library();
        library.printInventory();

        try {
            library.borrowBook("Clean Code");
            library.borrowBook("Clean Code");
        } catch (BookUnavailableException exception) {
            System.out.println("Custom exception message: " + exception.getMessage());
        }

        library.printInventory();
    }
}
