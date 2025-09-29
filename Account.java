import java.util.ArrayList;
import java.util.List;

public class Account {
    private final String accountNumber;
    private double balance;
    private final List<Transaction> history;

    public Account(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
        this.history = new ArrayList<>();
        history.add(new Transaction("Initial Deposit", initialBalance, balance));
    }

    public synchronized void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Enter a positive amount.");
            return;
        }
        balance += amount;
        history.add(new Transaction("Deposit", amount, balance));
        System.out.printf("Deposited: %.2f | New Balance: %.2f%n", amount, balance);
    }

    public synchronized void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Enter a positive amount.");
            return;
        }
        if (amount <= balance) {
            balance -= amount;
            history.add(new Transaction("Withdraw", amount, balance));
            System.out.printf("Withdrawn: %.2f | New Balance: %.2f%n", amount, balance);
        } else {
            System.out.println("Insufficient funds! Withdrawal failed.");
        }
    }

    public double getBalance() {
        return balance;
    }

    public void printHistory() {
        System.out.println("\nTransaction History for Account: " + accountNumber);
        for (Transaction t : history) {
            System.out.println(t);
        }
    }

    // Optionally expose history list (defensive copy) or other getters
    public List<Transaction> getHistory() {
        return new ArrayList<>(history);
    }
}