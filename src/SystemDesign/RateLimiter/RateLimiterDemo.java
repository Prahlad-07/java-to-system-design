/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package SystemDesign.RateLimiter;

/*
 * Topic: Design a Rate Limiter.
 * Problem: Allow only a limited number of requests for a user within a moving time window.
 * Core Entities: RateLimiter and per-client request history.
 * Important 1: Remove expired timestamps before counting current requests, otherwise the limiter will reject valid traffic.
 * Important 2: In interviews, compare fixed window, sliding window, token bucket, and leaky bucket approaches.
 * Interview Focus: This problem is common in backend interviews because it tests collections, time windows, and API protection logic.
 */
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

public class RateLimiterDemo {
    public static void main(String[] args) {
        RateLimiter limiter = new RateLimiter(3, 10);

        System.out.println(limiter.allow("user-1", 1));
        System.out.println(limiter.allow("user-1", 2));
        System.out.println(limiter.allow("user-1", 3));
        System.out.println(limiter.allow("user-1", 4));
        System.out.println(limiter.allow("user-1", 12));
    }
}

class RateLimiter {
    private final int maxRequests;
    private final int windowInSeconds;
    private final Map<String, Deque<Integer>> requestsByClient = new HashMap<>();

    RateLimiter(int maxRequests, int windowInSeconds) {
        this.maxRequests = maxRequests;
        this.windowInSeconds = windowInSeconds;
    }

    public boolean allow(String clientId, int currentSecond) {
        Deque<Integer> timestamps = requestsByClient.computeIfAbsent(clientId, ignored -> new ArrayDeque<>());

        while (!timestamps.isEmpty() && currentSecond - timestamps.peekFirst() >= windowInSeconds) {
            timestamps.pollFirst();
        }

        if (timestamps.size() >= maxRequests) {
            return false;
        }

        timestamps.offerLast(currentSecond);
        return true;
    }
}
