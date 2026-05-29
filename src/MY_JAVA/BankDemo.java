// Abstract Class
abstract class BankAccount {
    private String accountNumber;
    private String holderName;
    protected double balance;

    public BankAccount(String accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    // Encapsulation
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: ₹" + amount);
    }

    // Abstraction
    public abstract void withdraw(double amount);

    public void displayAccount() {
        System.out.println("Account No: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: ₹" + balance);
    }
}

// Savings Account
class SavingsAccount extends BankAccount {

    public SavingsAccount(String accountNumber, String holderName, double balance) {
        super(accountNumber, holderName, balance);
    }

    // Polymorphism (Method Overriding)
    @Override
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: ₹" + amount);
        } else {
            System.out.println("Insufficient Balance!");
        }
    }
}

// Current Account
class CurrentAccount extends BankAccount {

    public CurrentAccount(String accountNumber, String holderName, double balance) {
        super(accountNumber, holderName, balance);
    }

    @Override
    public void withdraw(double amount) {
        balance -= amount; // Overdraft allowed
        System.out.println("Withdrawn: ₹" + amount);
    }
}

// Main Class
public class BankDemo {
    public static void main(String[] args) {

        BankAccount acc1 = new SavingsAccount("SB101", "Fenil", 10000);
        BankAccount acc2 = new CurrentAccount("CA201", "Rahul", 5000);

        System.out.println("=== Savings Account ===");
        acc1.displayAccount();
        acc1.deposit(2000);
        acc1.withdraw(3000);
        System.out.println("Updated Balance: ₹" + acc1.getBalance());

        System.out.println("\n=== Current Account ===");
        acc2.displayAccount();
        acc2.deposit(1000);
        acc2.withdraw(8000);
        System.out.println("Updated Balance: ₹" + acc2.getBalance());
    }
}