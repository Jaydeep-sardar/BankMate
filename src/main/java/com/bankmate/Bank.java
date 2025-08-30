package com.bankmate;

import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;

/**
 * Bank class to manage multiple accounts and provide banking services
 */
public class Bank {
    private String bankName;
    private Map<String, BankAccount> accounts;

    public Bank(String bankName) {
        if (bankName == null || bankName.trim().isEmpty()) {
            throw new IllegalArgumentException("Bank name cannot be null or empty");
        }
        this.bankName = bankName.trim();
        this.accounts = new HashMap<>();
    }

    /**
     * Creates a new bank account
     * @param accountHolderName Name of the account holder
     * @param accountType Type of account to create
     * @param initialBalance Initial balance for the account
     * @return The created BankAccount
     */
    public BankAccount createAccount(String accountHolderName, AccountType accountType, double initialBalance) {
        BankAccount account = new BankAccount(accountHolderName, accountType, initialBalance);
        accounts.put(account.getAccountNumber(), account);
        return account;
    }

    /**
     * Creates a new bank account with zero initial balance
     * @param accountHolderName Name of the account holder
     * @param accountType Type of account to create
     * @return The created BankAccount
     */
    public BankAccount createAccount(String accountHolderName, AccountType accountType) {
        return createAccount(accountHolderName, accountType, 0.0);
    }

    /**
     * Retrieves an account by account number
     * @param accountNumber The account number to search for
     * @return The BankAccount if found, null otherwise
     */
    public BankAccount getAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }

    /**
     * Gets all accounts for a specific account holder
     * @param accountHolderName Name of the account holder
     * @return List of accounts belonging to the account holder
     */
    public List<BankAccount> getAccountsByHolder(String accountHolderName) {
        List<BankAccount> result = new ArrayList<>();
        for (BankAccount account : accounts.values()) {
            if (account.getAccountHolderName().equalsIgnoreCase(accountHolderName)) {
                result.add(account);
            }
        }
        return result;
    }

    /**
     * Removes an account from the bank
     * @param accountNumber The account number to remove
     * @return true if account was removed, false if not found
     */
    public boolean removeAccount(String accountNumber) {
        BankAccount account = accounts.get(accountNumber);
        if (account != null && !account.isActive()) {
            accounts.remove(accountNumber);
            return true;
        }
        return false;
    }

    /**
     * Applies interest to all active accounts
     */
    public void applyInterestToAllAccounts() {
        for (BankAccount account : accounts.values()) {
            if (account.isActive()) {
                account.applyInterest();
            }
        }
    }

    /**
     * Gets the total number of accounts
     * @return Number of accounts in the bank
     */
    public int getTotalAccountCount() {
        return accounts.size();
    }

    /**
     * Gets the number of active accounts
     * @return Number of active accounts
     */
    public int getActiveAccountCount() {
        int count = 0;
        for (BankAccount account : accounts.values()) {
            if (account.isActive()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculates total deposits across all accounts
     * @return Total amount deposited in all accounts
     */
    public double getTotalDeposits() {
        double total = 0;
        for (BankAccount account : accounts.values()) {
            if (account.getBalance() > 0) {
                total += account.getBalance();
            }
        }
        return total;
    }

    // Getters
    public String getBankName() {
        return bankName;
    }

    public List<BankAccount> getAllAccounts() {
        return new ArrayList<>(accounts.values());
    }

    @Override
    public String toString() {
        return String.format("Bank[%s] - Total Accounts: %d, Active: %d", 
            bankName, getTotalAccountCount(), getActiveAccountCount());
    }
}
