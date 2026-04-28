/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package Functional_Programming;

/*
 * Topic: Functional programming in Java.
 * Important 1: Focus on functional interfaces, lambda expressions, and passing behavior as method input.
 * Important 2: This style becomes much more useful when combined with streams and collections.
 */

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

@FunctionalInterface
interface PriceFormatter {
    String format(double amount);
}

public class Functionalnterface {
    public static void main(String[] args) {
        List<Double> orderTotals = List.of(149.99, 999.00, 40.50, 650.75);

        Predicate<Double> highValueOrder = total -> total >= 500;
        Function<Double, Double> addTax = total -> total * 1.18;
        Consumer<String> logger = message -> System.out.println("[LOG] " + message);
        PriceFormatter formatter = total -> String.format("INR %.2f", total);

        orderTotals.stream()
                .filter(highValueOrder)
                .map(addTax)
                .map(formatter::format)
                .forEach(amount -> logger.accept("High value order after tax: " + amount));
    }
}
