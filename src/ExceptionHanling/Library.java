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
import java.util.LinkedHashMap;
import java.util.Map;

public class Library {
    private final Map<String, Integer> inventory = new LinkedHashMap<>();

    public Library() {
        inventory.put("Clean Code", 1);
        inventory.put("Design Patterns", 2);
        inventory.put("Effective Java", 1);
    }

    public void borrowBook(String title) throws BookUnavailableException {
        Integer count = inventory.get(title);
        if (count == null || count == 0) {
            throw new BookUnavailableException("Book not available: " + title);
        }

        inventory.put(title, count - 1);
        System.out.println("Issued book: " + title);
    }

    public void returnBook(String title) {
        int count = inventory.getOrDefault(title, 0);
        inventory.put(title, count + 1);
        System.out.println("Returned book: " + title);
    }

    public void printInventory() {
        System.out.println("Current inventory: " + inventory);
    }
}
