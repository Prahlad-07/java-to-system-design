package OOP;

public class SavingAccount extends BankAccount{
    @Override
    public void deposite(double amount) {
        System.out.println("Deposited");
    }

    @Override
    public void withDraw(double amount) {
        System.out.println("WithDrawn");

    }
}
