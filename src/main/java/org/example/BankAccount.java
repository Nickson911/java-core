package org.example;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class BankAccount {
    private final int accountNumber;
    private double balance;
    private final Lock lock;
    private static int nextAccountNumber = 1;

    public BankAccount(double initialBalance) {
        this.accountNumber = nextAccountNumber++;
        this.balance = initialBalance;
        this.lock = new ReentrantLock();
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        lock.lock();
        try {
            balance += amount;
            System.out.println("Account " + accountNumber + ": deposited " + amount +
                    ", new balance: " + balance);
        } finally {
            lock.unlock();
        }
    }

    public boolean withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive");
        }
        lock.lock();
        try {
            if (balance >= amount) {
                balance -= amount;
                System.out.println("Account " + accountNumber + ": withdrew " + amount +
                        ", new balance: " + balance);
                return true;
            }
            System.out.println("Account " + accountNumber + ": insufficient funds for withdrawal " + amount);
            return false;
        } finally {
            lock.unlock();
        }
    }

    public double getBalance() {
        lock.lock();
        try {
            return balance;
        } finally {
            lock.unlock();
        }
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    Lock getLock() {
        return lock;
    }
}
