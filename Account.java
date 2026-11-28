package transaction;

import java.util.ArrayList;
import java.util.List;

// Lab 5: package 'transaction' - class Account with deposit and withdrawal.
public class Account {
    private final String accountNumber;
    private double balance;
    private final List<String> history = new ArrayList<>();

    public Account(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        history.add(String.format("OPENING BALANCE  Rs. %10.2f", balance));
    }

    public String getAccountNumber() { return accountNumber; }

    public double getBalance() { return balance; }

    public List<String> getHistory() { return history; }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit failed: amount must be positive.");
            history.add(String.format("DEPOSIT FAILED   Rs. %10.2f (invalid amount)", amount));
            return;
        }
        balance += amount;
        System.out.println("Deposited Rs. " + amount + " | New balance: Rs. " + balance);
        history.add(String.format("DEPOSIT          Rs. %10.2f", amount));
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal failed: amount must be positive.");
            history.add(String.format("WITHDRAW FAILED  Rs. %10.2f (invalid amount)", amount));
        } else if (amount > balance) {
            System.out.println("Withdrawal failed: insufficient balance (available Rs. " + balance + ").");
            history.add(String.format("WITHDRAW FAILED  Rs. %10.2f (insufficient funds)", amount));
        } else {
            balance -= amount;
            System.out.println("Withdrew Rs. " + amount + " | New balance: Rs. " + balance);
            history.add(String.format("WITHDRAWAL       Rs. %10.2f", amount));
        }
    }
}
