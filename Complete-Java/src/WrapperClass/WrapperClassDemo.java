/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package WrapperClass;

/*
 * Topic: Wrapper classes in Java.
 * Important 1: Wrapper classes allow primitive values to work with collections and object-based APIs.
 * Important 2: Learn parsing, autoboxing, and unboxing because they appear in normal day-to-day Java code.
 */
import java.util.ArrayList;
import java.util.List;

public class WrapperClassDemo {
    public static void main(String[] args) {
        Integer activeUsers = Integer.valueOf(120);
        int newUsers = Integer.parseInt("35");
        double averageRating = Double.parseDouble("4.8");

        List<Integer> responseTimes = new ArrayList<>();
        responseTimes.add(120);
        responseTimes.add(95);
        responseTimes.add(110);

        int totalResponseTime = 0;
        for (Integer responseTime : responseTimes) {
            totalResponseTime += responseTime;
        }

        double averageResponseTime = (double) totalResponseTime / responseTimes.size();

        System.out.println("Active users (wrapper): " + activeUsers);
        System.out.println("New users parsed from text: " + newUsers);
        System.out.println("Average rating parsed from text: " + averageRating);
        System.out.println("Average response time: " + averageResponseTime + " ms");
    }
}
