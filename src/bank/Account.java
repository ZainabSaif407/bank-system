/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bank;

/**
 *
 * @author Zainab
 */
public class Account {
    private String id;
    private double balance;

    public Account(String id, double initialBalance) {
        if (initialBalance < 0) throw new IllegalArgumentException("Negative balance");
        this.id = id;
        this.balance = initialBalance;
    }

    public String getId() {
        return id;
    }
    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0 || amount > balance) throw new IllegalArgumentException("Invalid amount");
        balance -= amount;
    }

    public void transferTo(Account target, double amount) {
        if (target == null) throw new IllegalArgumentException("Target is null");
        withdraw(amount);
        target.deposit(amount);
    }
}
