/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package DesignPatterns.Structural;

/*
 * Topic: Adapter Pattern.
 * Problem: Make two incompatible interfaces work together without changing their original code.
 * Core Entities: Target interface, adaptee class, and adapter implementation.
 * Important 1: Adapter is useful when integrating legacy code or third-party libraries into a cleaner application interface.
 * Important 2: In interviews, explain the difference between adapting behavior and simply wrapping a class.
 * Interview Focus: This pattern is common in integration-style questions.
 */
public class AdapterPatternDemo {
    public static void main(String[] args) {
        PaymentGateway gateway = new LegacyBankAdapter(new LegacyBankApi());
        gateway.pay(1500.0);
    }
}

interface PaymentGateway {
    void pay(double amount);
}

class LegacyBankApi {
    public void makeTransfer(double money) {
        System.out.println("Legacy bank transfer completed for amount: " + money);
    }
}

class LegacyBankAdapter implements PaymentGateway {
    private final LegacyBankApi legacyBankApi;

    LegacyBankAdapter(LegacyBankApi legacyBankApi) {
        this.legacyBankApi = legacyBankApi;
    }

    @Override
    public void pay(double amount) {
        legacyBankApi.makeTransfer(amount);
    }
}
