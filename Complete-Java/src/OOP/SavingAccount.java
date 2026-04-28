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
public class SavingAccount extends BankAccount {
    private final double minimumBalance;

    public SavingAccount(String accountNumber, double openingBalance, double minimumBalance) {
        super(accountNumber, openingBalance);
        this.minimumBalance = minimumBalance;
    }

    @Override
    public boolean withdraw(double amount) {
        validatePositive(amount);
        if (balance - amount < minimumBalance) {
            return false;
        }
        balance -= amount;
        return true;
    }
}
