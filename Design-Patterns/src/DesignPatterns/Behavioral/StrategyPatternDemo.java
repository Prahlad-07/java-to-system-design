/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package DesignPatterns.Behavioral;

/*
 * Topic: Strategy Pattern.
 * Problem: Select one behavior from multiple interchangeable implementations at runtime.
 * Core Entities: Strategy interface, concrete strategies, and context class.
 * Important 1: Strategy removes large conditional chains and makes behavior swappable.
 * Important 2: In interviews, show how the context depends on the interface, not on one algorithm.
 * Interview Focus: This is one of the most practical behavioral patterns for service-layer design.
 */
public class StrategyPatternDemo {
    public static void main(String[] args) {
        PaymentService paymentService = new PaymentService(new CardPaymentStrategy());
        paymentService.pay(1200.0);

        paymentService.changeStrategy(new UpiPaymentStrategy());
        paymentService.pay(700.0);
    }
}

interface PaymentStrategy {
    void pay(double amount);
}

class CardPaymentStrategy implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Paid by card: " + amount);
    }
}

class UpiPaymentStrategy implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Paid by UPI: " + amount);
    }
}

class PaymentService {
    private PaymentStrategy paymentStrategy;

    PaymentService(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void changeStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void pay(double amount) {
        paymentStrategy.pay(amount);
    }
}
