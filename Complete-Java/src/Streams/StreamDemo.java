/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package Streams;

/*
 * Topic: Stream API in Java.
 * Important 1: Streams help process collections declaratively instead of writing every loop manually.
 * Important 2: The common learning flow is `filter`, `map`, `sort`, `reduce`, and `collect`.
 */
import java.util.Comparator;
import java.util.List;

public class StreamDemo {
    public static void main(String[] args) {
        List<Integer> responseTimes = List.of(180, 90, 230, 110, 95);

        List<Integer> slowRequests = responseTimes.stream()
                .filter(time -> time > 100)
                .sorted(Comparator.reverseOrder())
                .toList();

        int totalSlowTime = slowRequests.stream()
                .mapToInt(Integer::intValue)
                .sum();

        System.out.println("Slow requests: " + slowRequests);
        System.out.println("Total time of slow requests: " + totalSlowTime);
    }
}
