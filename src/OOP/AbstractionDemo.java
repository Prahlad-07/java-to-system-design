package OOP;

/*
abstraction-->hiding then implementation details, only the user needed functionality
would be showes up to the user,
it is used to reduce the complexity for end user;

we can implement abstraction in java in two-way-->
first-- using abstract classes
second--> using interfaces


abstract class is declared using abstract keyboard;

a method that define in this class these method only contain there body
 */
public class AbstractionDemo {
    public static void main(String[] args) {
        SavingAccount savingAccount = new SavingAccount();
        savingAccount.deposite(983.3);
    }
}
