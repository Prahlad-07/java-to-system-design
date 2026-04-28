/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package CollectionFramework;

/*
 * Topic: Queue in the Collection Framework.
 * Important 1: Queue is useful for FIFO processing where the oldest item should be handled first.
 * Important 2: `offer`, `poll`, and `peek` are the first methods to learn for queue-based problems.
 */
import java.util.ArrayDeque;
import java.util.Queue;

public class QueueDemo {
    public static void main(String[] args) {
        Queue<String> supportTickets = new ArrayDeque<>();
        supportTickets.offer("Reset password");
        supportTickets.offer("Payment failed");
        supportTickets.offer("Login locked");

        System.out.println("Next ticket: " + supportTickets.peek());

        while (!supportTickets.isEmpty()) {
            System.out.println("Processing: " + supportTickets.poll());
        }
    }
}
