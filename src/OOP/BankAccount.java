/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package OOP;

/*
 * Topic: Object-oriented programming in Java.
 * Important 1: Focus on encapsulation, inheritance, abstraction, constructors, and polymorphism one by one.
 * Important 2: The real goal is not theory only, but modeling data and behavior together in clean classes.
 */
public abstract class BankAccount {
    private final String accountNumber;
    protected double balance;

    protected BankAccount(String accountNumber, double openingBalance) {
        this.accountNumber = accountNumber;
        this.balance = openingBalance;
    }

    public void deposit(double amount) {
        validatePositive(amount);
        balance += amount;
    }

    public abstract boolean withdraw(double amount);

    protected void validatePositive(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive.");
        }
    }

    public void printStatement() {
        System.out.println(getClass().getSimpleName() + " [" + accountNumber + "] balance: " + balance);
    }
}
