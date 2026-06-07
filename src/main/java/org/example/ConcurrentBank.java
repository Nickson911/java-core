package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class ConcurrentBank {
    private final List<BankAccount> accounts = Collections.synchronizedList(new ArrayList<>());
    private static final long TIMEOUT = 1000;

    public BankAccount createAccount(double initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative");
        }
        BankAccount account = new BankAccount(initialBalance);
        accounts.add(account);
        System.out.println("Created account " + account.getAccountNumber() +
                " with balance: " + initialBalance);
        return account;
    }

    public boolean transfer(BankAccount fromAccount, BankAccount toAccount, double amount) {
        if (fromAccount == null || toAccount == null) {
            throw new IllegalArgumentException("Accounts cannot be null");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Transfer amount must be positive");
        }
        if (fromAccount == toAccount) {
            throw new IllegalArgumentException("Cannot transfer to the same account");
        }
        BankAccount firstLock = fromAccount.getAccountNumber() < toAccount.getAccountNumber()
                ? fromAccount : toAccount;
        BankAccount secondLock = fromAccount.getAccountNumber() < toAccount.getAccountNumber()
                ? toAccount : fromAccount;

        try {
            if (firstLock.getLock().tryLock(TIMEOUT, TimeUnit.MILLISECONDS)) {
                try {
                    if (secondLock.getLock().tryLock(TIMEOUT, TimeUnit.MILLISECONDS)) {
                        try {
                            if (fromAccount.getBalance() >= amount) {
                                fromAccount.withdraw(amount);
                                toAccount.deposit(amount);
                                System.out.println("Transferred " + amount +
                                        " from account " + fromAccount.getAccountNumber() +
                                        " to account " + toAccount.getAccountNumber());
                                return true;
                            } else {
                                System.out.println("Transfer failed: insufficient funds in account " +
                                        fromAccount.getAccountNumber());
                                return false;
                            }
                        } finally {
                            secondLock.getLock().unlock();
                        }
                    }
                } finally {
                    firstLock.getLock().unlock();
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Transfer interrupted");
        }
        return false;
    }

    public double getTotalBalance() {
        double total = 0;
        synchronized (accounts) {
            for (BankAccount account : accounts) {
                total += account.getBalance();
            }
        }
        return total;
    }
}
