package com.bankmate;

import java.util.List;
import java.util.Scanner;

/**
 * Main application class demonstrating the banking system
 */
public class BankingApp {
    private Bank bank;
    private Scanner scanner;

    public BankingApp() {
        this.bank = new Bank("BankMate Financial Services");
        this.scanner = new Scanner(System.in);
    }

    public void run() {
        System.out.println("=================================");
        System.out.println("Welcome to " + bank.getBankName());
        System.out.println("=================================");

        // Create some sample accounts for demonstration
        createSampleAccounts();

        boolean running = true;
        while (running) {
            displayMenu();
            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    createNewAccount();
                    break;
                case 2:
                    performDeposit();
                    break;
                case 3:
                    performWithdrawal();
                    break;
                case 4:
                    performTransfer();
                    break;
                case 5:
                    checkBalance();
                    break;
                case 6:
                    viewTransactionHistory();
                    break;
                case 7:
                    applyInterest();
                    break;
                case 8:
                    displayBankSummary();
                    break;
                case 9:
                    running = false;
                    System.out.println("Thank you for using " + bank.getBankName() + "!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
            System.out.println();
        }
    }

    private void displayMenu() {
        System.out.println("\n--- Banking System Menu ---");
        System.out.println("1. Create New Account");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Transfer Money");
        System.out.println("5. Check Balance");
        System.out.println("6. View Transaction History");
        System.out.println("7. Apply Interest to All Accounts");
        System.out.println("8. Bank Summary");
        System.out.println("9. Exit");
    }

    private void createSampleAccounts() {
        bank.createAccount("John Doe", AccountType.CHECKING, 1000.0);
        bank.createAccount("Jane Smith", AccountType.SAVINGS, 5000.0);
        bank.createAccount("Bob Johnson", AccountType.PREMIUM, 2500.0);
        System.out.println("Sample accounts created for demonstration.");
    }

    private void createNewAccount() {
        System.out.println("\n--- Create New Account ---");
        String name = getStringInput("Enter account holder name: ");
        
        System.out.println("Account Types:");
        AccountType[] types = AccountType.values();
        for (int i = 0; i < types.length; i++) {
            System.out.printf("%d. %s (Interest: %.2f%%, Overdraft: $%.2f)\n", 
                i + 1, types[i].getDisplayName(), 
                types[i].getInterestRate() * 100, types[i].getOverdraftLimit());
        }
        
        int typeChoice = getIntInput("Select account type (1-" + types.length + "): ");
        if (typeChoice < 1 || typeChoice > types.length) {
            System.out.println("Invalid account type selected.");
            return;
        }
        
        double initialBalance = getDoubleInput("Enter initial balance: ");
        
        try {
            BankAccount account = bank.createAccount(name, types[typeChoice - 1], initialBalance);
            System.out.println("Account created successfully!");
            System.out.println(account);
        } catch (Exception e) {
            System.out.println("Error creating account: " + e.getMessage());
        }
    }

    private void performDeposit() {
        System.out.println("\n--- Deposit Money ---");
        BankAccount account = selectAccount();
        if (account == null) return;

        double amount = getDoubleInput("Enter deposit amount: ");
        try {
            account.deposit(amount);
            System.out.printf("Successfully deposited $%.2f. New balance: $%.2f\n", 
                amount, account.getBalance());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void performWithdrawal() {
        System.out.println("\n--- Withdraw Money ---");
        BankAccount account = selectAccount();
        if (account == null) return;

        double amount = getDoubleInput("Enter withdrawal amount: ");
        try {
            if (account.withdraw(amount)) {
                System.out.printf("Successfully withdrew $%.2f. New balance: $%.2f\n", 
                    amount, account.getBalance());
            } else {
                System.out.println("Insufficient funds for withdrawal.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void performTransfer() {
        System.out.println("\n--- Transfer Money ---");
        System.out.println("Select source account:");
        BankAccount sourceAccount = selectAccount();
        if (sourceAccount == null) return;

        System.out.println("Select destination account:");
        BankAccount targetAccount = selectAccount();
        if (targetAccount == null) return;

        double amount = getDoubleInput("Enter transfer amount: ");
        try {
            if (sourceAccount.transfer(targetAccount, amount)) {
                System.out.printf("Successfully transferred $%.2f from %s to %s\n", 
                    amount, sourceAccount.getAccountNumber(), targetAccount.getAccountNumber());
                System.out.printf("Source balance: $%.2f, Target balance: $%.2f\n", 
                    sourceAccount.getBalance(), targetAccount.getBalance());
            } else {
                System.out.println("Transfer failed: Insufficient funds.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void checkBalance() {
        System.out.println("\n--- Check Balance ---");
        BankAccount account = selectAccount();
        if (account == null) return;

        System.out.println(account);
        System.out.printf("Current Balance: $%.2f\n", account.getBalance());
    }

    private void viewTransactionHistory() {
        System.out.println("\n--- Transaction History ---");
        BankAccount account = selectAccount();
        if (account == null) return;

        List<Transaction> transactions = account.getTransactionHistory();
        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        System.out.printf("Transaction History for %s:\n", account.getAccountNumber());
        System.out.println("----------------------------------------");
        for (Transaction transaction : transactions) {
            System.out.println(transaction);
        }
        System.out.printf("Total Transactions: %d\n", transactions.size());
    }

    private void applyInterest() {
        System.out.println("\n--- Apply Interest ---");
        bank.applyInterestToAllAccounts();
        System.out.println("Interest applied to all eligible accounts.");
        displayBankSummary();
    }

    private void displayBankSummary() {
        System.out.println("\n--- Bank Summary ---");
        System.out.println(bank);
        System.out.printf("Total Deposits: $%.2f\n", bank.getTotalDeposits());
        
        System.out.println("\nAll Accounts:");
        System.out.println("----------------------------------------");
        for (BankAccount account : bank.getAllAccounts()) {
            System.out.println(account);
        }
    }

    private BankAccount selectAccount() {
        List<BankAccount> accounts = bank.getAllAccounts();
        if (accounts.isEmpty()) {
            System.out.println("No accounts available.");
            return null;
        }

        System.out.println("Available Accounts:");
        for (int i = 0; i < accounts.size(); i++) {
            System.out.printf("%d. %s\n", i + 1, accounts.get(i));
        }

        int choice = getIntInput("Select account (1-" + accounts.size() + "): ");
        if (choice < 1 || choice > accounts.size()) {
            System.out.println("Invalid account selection.");
            return null;
        }

        return accounts.get(choice - 1);
    }

    private String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double value = Double.parseDouble(scanner.nextLine().trim());
                if (value < 0) {
                    System.out.println("Please enter a non-negative amount.");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid amount.");
            }
        }
    }

    public static void main(String[] args) {
        new BankingApp().run();
    }
}
