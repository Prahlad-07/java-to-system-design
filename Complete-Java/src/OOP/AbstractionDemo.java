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
public class AbstractionDemo {
    public static void main(String[] args) {
        BankAccount savingAccount = new SavingAccount("SAV-101", 15000, 1000);
        BankAccount currentAccount = new CurrentAccount("CUR-201", 10000, 5000);

        savingAccount.deposit(2500);
        currentAccount.deposit(1000);

        System.out.println("Savings withdraw success: " + savingAccount.withdraw(12000));
        System.out.println("Current withdraw success: " + currentAccount.withdraw(14000));

        savingAccount.printStatement();
        currentAccount.printStatement();
    }
}
