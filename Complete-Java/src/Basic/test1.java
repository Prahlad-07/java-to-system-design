/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package Basic;

/*
 * Topic: Basic Java syntax and standard library usage.
 * Important 1: Follow the variables, loops, lists, and maps line by line because these are the building blocks of every Java program.
 * Important 2: Run the class and compare the output with the code so control flow becomes easy to read.
 */
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class test1 {
    public static void main(String[] args) {
        BasicsDemo demo = new BasicsDemo();
        demo.run();
    }
}

final class BasicsDemo {
    void run() {
        String serviceName = "Order Service";
        int activeOrders = 3;
        double averageLatencyMs = 124.5;
        boolean healthy = true;

        List<String> processingSteps = new ArrayList<>();
        processingSteps.add("Validate request");
        processingSteps.add("Reserve inventory");
        processingSteps.add("Save order");

        Map<String, Integer> ordersByStatus = new LinkedHashMap<>();
        ordersByStatus.put("PENDING", 2);
        ordersByStatus.put("CONFIRMED", 1);

        System.out.println("Service: " + serviceName);
        System.out.println("Active orders: " + activeOrders);
        System.out.println("Average latency: " + averageLatencyMs + " ms");
        System.out.println("Healthy: " + healthy);

        for (int index = 0; index < processingSteps.size(); index++) {
            System.out.println("Step " + (index + 1) + ": " + processingSteps.get(index));
        }

        int totalOrders = 0;
        for (int count : ordersByStatus.values()) {
            totalOrders += count;
        }

        System.out.println("Orders by status: " + ordersByStatus);
        System.out.println("Total orders counted from the map: " + totalOrders);
    }
}
