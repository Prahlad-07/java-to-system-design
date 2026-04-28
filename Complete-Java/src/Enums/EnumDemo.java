/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package Enums;

/*
 * Topic: Enum in Java.
 * Important 1: Enum is best when values are fixed and known in advance.
 * Important 2: Enum makes state handling safer and more readable than random strings.
 */
public class EnumDemo {
    public static void main(String[] args) {
        OrderStatus status = OrderStatus.SHIPPED;

        System.out.println("Current status: " + status);
        System.out.println("Can deliver now: " + status.canDeliver());
    }
}

enum OrderStatus {
    CREATED,
    PAID,
    SHIPPED,
    DELIVERED;

    public boolean canDeliver() {
        return this == SHIPPED;
    }
}
