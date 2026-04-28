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
public class ExceptionDemo {
    public static void main(String[] args) {
        System.out.println("Valid seat count: " + parseSeatCount("12"));
        System.out.println("Invalid seat count falls back to: " + parseSeatCount("twelve"));
    }

    private static int parseSeatCount(String rawSeatCount) {
        try {
            return Integer.parseInt(rawSeatCount);
        } catch (NumberFormatException exception) {
            System.out.println("Could not parse seat count from: " + rawSeatCount);
            return 0;
        } finally {
            System.out.println("Finished parsing input: " + rawSeatCount);
        }
    }
}
