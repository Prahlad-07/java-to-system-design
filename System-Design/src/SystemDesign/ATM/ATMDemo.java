/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package SystemDesign.ATM;

/*
 * Topic: Design an ATM system.
 * Problem: Support card authentication, balance inquiry, cash withdrawal, and ATM cash availability checks.
 * Core Entities: ATM, Card, and BankAccount.
 * Important 1: Separate bank account data from ATM machine state because account balance and machine cash are different concerns.
 * Important 2: In interviews, discuss transaction history, failed PIN attempts, deposit flow, and note denomination handling.
 * Interview Focus: This problem is asked often because it mixes validation, security checks, and business rules in a simple workflow.
 */
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

public class ATMDemo {
    public static void main(String[] args) {
        ATM atm = new ATM(20_000);
        BankAccount prahladAccount = new BankAccount("ACC-101", "1234", 15_000);
        Card prahladCard = new Card("CARD-101", "ACC-101");

        atm.registerAccount(prahladCard, prahladAccount);

        System.out.println("Balance before withdrawal: " + atm.checkBalance(prahladCard, "1234").orElse(-1.0));
        System.out.println("Withdraw 4000 success: " + atm.withdraw(prahladCard, "1234", 4_000));
        System.out.println("Balance after withdrawal: " + atm.checkBalance(prahladCard, "1234").orElse(-1.0));
        System.out.println("ATM remaining cash: " + atm.getAvailableCash());
    }
}

class ATM {
    private final Map<String, BankAccount> accountsByCardNumber = new LinkedHashMap<>();
    private int availableCash;

    ATM(int availableCash) {
        this.availableCash = availableCash;
    }

    public void registerAccount(Card card, BankAccount bankAccount) {
        accountsByCardNumber.put(card.cardNumber(), bankAccount);
    }

    public Optional<Double> checkBalance(Card card, String pin) {
        BankAccount bankAccount = authenticate(card, pin);
        return bankAccount == null ? Optional.empty() : Optional.of(bankAccount.getBalance());
    }

    public boolean withdraw(Card card, String pin, int amount) {
        BankAccount bankAccount = authenticate(card, pin);
        if (bankAccount == null || amount <= 0 || availableCash < amount || bankAccount.getBalance() < amount) {
            return false;
        }

        bankAccount.debit(amount);
        availableCash -= amount;
        return true;
    }

    public int getAvailableCash() {
        return availableCash;
    }

    private BankAccount authenticate(Card card, String pin) {
        BankAccount bankAccount = accountsByCardNumber.get(card.cardNumber());
        if (bankAccount == null || !bankAccount.isPinValid(pin)) {
            return null;
        }
        return bankAccount;
    }
}

class BankAccount {
    private final String accountNumber;
    private final String pin;
    private double balance;

    BankAccount(String accountNumber, String pin, double balance) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = balance;
    }

    public boolean isPinValid(String enteredPin) {
        return pin.equals(enteredPin);
    }

    public double getBalance() {
        return balance;
    }

    public void debit(double amount) {
        balance -= amount;
    }
}

record Card(String cardNumber, String accountNumber) {
}
