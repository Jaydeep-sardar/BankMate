package com.bankmate;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Core BankAccount class implementing banking operations with transaction tracking
 * Supports deposits, withdrawals, interest calculations, and overdraft protection
 */
public class BankAccount {
    private String accountNumber;
    private String accountHolderName;
    private double balance;
    private AccountType accountType;
    private List<Transaction> transactionHistory;
    private boolean isActive;

    public BankAccount(String accountHolderName, AccountType accountType) {
        this(accountHolderName, accountType, 0.0);
    }

    public BankAccount(String accountHolderName, AccountType accountType, double initialBalance) {
        if (accountHolderName == null || accountHolderName.trim().isEmpty()) {
            throw new IllegalArgumentException("Account holder name cannot be null or empty");
        }
        if (accountType == null) {
            throw new IllegalArgumentException("Account type cannot be null");
        }
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative");
        }

        this.accountNumber = generateAccountNumber();
        this.accountHolderName = accountHolderName.trim();
        this.accountType = accountType;
        this.balance = initialBalance;
        this.transactionHistory = new ArrayList<>();
        this.isActive = true;

        if (initialBalance > 0) {
            addTransaction(TransactionType.DEPOSIT, initialBalance, "Initial deposit");
        }
    }

    /**
     * Deposits money into the account
     * @param amount The amount to deposit
     * @throws IllegalArgumentException if amount is not positive
     * @throws IllegalStateException if account is not active
     */
    public void deposit(double amount) {
        validateTransaction(amount);
        
        balance += amount;
        addTransaction(TransactionType.DEPOSIT, amount, "Cash deposit");
    }

    /**
     * Withdraws money from the account with overdraft protection
     * @param amount The amount to withdraw
     * @return true if withdrawal successful, false if insufficient funds
     * @throws IllegalArgumentException if amount is not positive
     * @throws IllegalStateException if account is not active
     */
    public boolean withdraw(double amount) {
        validateTransaction(amount);

        double newBalance = balance - amount;
        
        // Check if withdrawal would exceed overdraft limit
        if (newBalance < accountType.getOverdraftLimit()) {
            return false; // Insufficient funds
        }

        balance = newBalance;
        addTransaction(TransactionType.WITHDRAWAL, amount, "Cash withdrawal");

        // Apply overdraft fee if balance goes negative
        if (balance < 0 && accountType.getOverdraftFee() > 0) {
            balance -= accountType.getOverdraftFee();
            addTransaction(TransactionType.OVERDRAFT_FEE, accountType.getOverdraftFee(), "Overdraft fee");
        }

        return true;
    }

    /**
     * Transfers money to another account
     * @param targetAccount The account to transfer to
     * @param amount The amount to transfer
     * @return true if transfer successful, false otherwise
     */
    public boolean transfer(BankAccount targetAccount, double amount) {
        if (targetAccount == null) {
            throw new IllegalArgumentException("Target account cannot be null");
        }
        if (targetAccount == this) {
            throw new IllegalArgumentException("Cannot transfer to the same account");
        }
        if (!targetAccount.isActive()) {
            throw new IllegalStateException("Target account is not active");
        }

        validateTransaction(amount);

        double newBalance = balance - amount;
        if (newBalance < accountType.getOverdraftLimit()) {
            return false; // Insufficient funds
        }

        // Process the transfer
        balance = newBalance;
        targetAccount.balance += amount;

        // Record transactions
        addTransaction(TransactionType.TRANSFER_OUT, amount, 
            "Transfer to " + targetAccount.getAccountNumber());
        targetAccount.addTransaction(TransactionType.TRANSFER_IN, amount, 
            "Transfer from " + this.getAccountNumber());

        // Apply overdraft fee if applicable
        if (balance < 0 && accountType.getOverdraftFee() > 0) {
            balance -= accountType.getOverdraftFee();
            addTransaction(TransactionType.OVERDRAFT_FEE, accountType.getOverdraftFee(), "Overdraft fee");
        }

        return true;
    }

    /**
     * Calculates and applies interest to the account
     * Only applies interest if balance is positive
     */
    public void applyInterest() {
        if (!isActive) {
            throw new IllegalStateException("Cannot apply interest to inactive account");
        }

        if (balance > 0) {
            double interest = balance * accountType.getInterestRate();
            if (interest > 0) {
                balance += interest;
                addTransaction(TransactionType.INTEREST, interest, 
                    String.format("Interest at %.2f%%", accountType.getInterestRate() * 100));
            }
        }
    }

    /**
     * Closes the account
     * @throws IllegalStateException if balance is not zero
     */
    public void closeAccount() {
        if (balance != 0) {
            throw new IllegalStateException("Cannot close account with non-zero balance");
        }
        this.isActive = false;
    }

    /**
     * Gets transaction history within a specified range
     * @param startIndex Starting index (inclusive)
     * @param endIndex Ending index (exclusive)
     * @return List of transactions in the specified range
     */
    public List<Transaction> getTransactionHistory(int startIndex, int endIndex) {
        if (startIndex < 0 || endIndex > transactionHistory.size() || startIndex > endIndex) {
            throw new IndexOutOfBoundsException("Invalid range specified");
        }
        return new ArrayList<>(transactionHistory.subList(startIndex, endIndex));
    }

    /**
     * Gets the most recent transactions
     * @param count Number of recent transactions to retrieve
     * @return List of recent transactions
     */
    public List<Transaction> getRecentTransactions(int count) {
        if (count < 0) {
            throw new IllegalArgumentException("Count cannot be negative");
        }
        
        int size = transactionHistory.size();
        int startIndex = Math.max(0, size - count);
        return new ArrayList<>(transactionHistory.subList(startIndex, size));
    }

    // Private helper methods
    private void validateTransaction(double amount) {
        if (!isActive) {
            throw new IllegalStateException("Account is not active");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
    }

    private void addTransaction(TransactionType type, double amount, String description) {
        String transactionId = UUID.randomUUID().toString().substring(0, 8);
        Transaction transaction = new Transaction(transactionId, type, amount, description, balance);
        transactionHistory.add(transaction);
    }

    private String generateAccountNumber() {
        return "ACC" + UUID.randomUUID().toString().replace("-", "").substring(0, 10).toUpperCase();
    }

    // Getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    public AccountType getAccountType() {
        return accountType;
    }

    public List<Transaction> getTransactionHistory() {
        return new ArrayList<>(transactionHistory);
    }

    public boolean isActive() {
        return isActive;
    }

    public int getTransactionCount() {
        return transactionHistory.size();
    }

    @Override
    public String toString() {
        return String.format("Account[%s] - %s (%s): $%.2f %s", 
            accountNumber, accountHolderName, accountType.getDisplayName(), 
            balance, isActive ? "ACTIVE" : "CLOSED");
    }
}
