/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package DateTime;

/*
 * Topic: Date and time API in Java.
 * Important 1: Prefer `LocalDate`, `LocalTime`, and `LocalDateTime` from `java.time` instead of old date APIs.
 * Important 2: This API is immutable and much easier to read when working with scheduling or deadlines.
 */
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class DateTimeDemo {
    public static void main(String[] args) {
        LocalDate interviewDate = LocalDate.of(2026, 5, 2);
        LocalTime interviewTime = LocalTime.of(10, 30);
        LocalDateTime interviewSlot = LocalDateTime.of(interviewDate, interviewTime);

        System.out.println("Interview date: " + interviewDate);
        System.out.println("Interview time: " + interviewTime);
        System.out.println("Interview slot: " + interviewSlot);
        System.out.println("One day before: " + interviewDate.minusDays(1));
    }
}
