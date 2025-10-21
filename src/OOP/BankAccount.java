package OOP;

abstract public class BankAccount {
    private String accountNumber;
    private double amount;
    public abstract void deposite(double amount);
    public abstract void withDraw(double amount);
}
