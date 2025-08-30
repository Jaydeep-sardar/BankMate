package com.bankmate;

import java.util.List;

/**
 * Demonstration class showcasing BankMate banking system features
 */
public class BankingDemo {
    
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("BankMate Banking System Demonstration");
        System.out.println("========================================\n");

        // Create a bank
        Bank bank = new Bank("BankMate Financial Services");
        System.out.println("Created bank: " + bank.getBankName());

        // Create different types of accounts
        System.out.println("\n--- Creating Accounts ---");
        BankAccount johnSavings = bank.createAccount("John Doe", AccountType.SAVINGS, 2000.0);
        BankAccount janeChecking = bank.createAccount("Jane Smith", AccountType.CHECKING, 1500.0);
        BankAccount bobPremium = bank.createAccount("Bob Johnson", AccountType.PREMIUM, 5000.0);

        System.out.println("Created accounts:");
        System.out.println("  " + johnSavings);
        System.out.println("  " + janeChecking);
        System.out.println("  " + bobPremium);

        // Demonstrate deposits
        System.out.println("\n--- Deposit Operations ---");
        johnSavings.deposit(500.0);
        janeChecking.deposit(300.0);
        bobPremium.deposit(1000.0);

        System.out.println("After deposits:");
        System.out.println("  John's Savings: $" + String.format("%.2f", johnSavings.getBalance()));
        System.out.println("  Jane's Checking: $" + String.format("%.2f", janeChecking.getBalance()));
        System.out.println("  Bob's Premium: $" + String.format("%.2f", bobPremium.getBalance()));

        // Demonstrate withdrawals
        System.out.println("\n--- Withdrawal Operations ---");
        boolean johnWithdraw = johnSavings.withdraw(300.0);
        boolean janeWithdraw = janeChecking.withdraw(2000.0); // Will trigger overdraft
        boolean bobWithdraw = bobPremium.withdraw(1500.0);

        System.out.println("Withdrawal results:");
        System.out.println("  John's withdrawal ($300): " + (johnWithdraw ? "SUCCESS" : "FAILED"));
        System.out.println("  Jane's withdrawal ($2000): " + (janeWithdraw ? "SUCCESS" : "FAILED"));
        System.out.println("  Bob's withdrawal ($1500): " + (bobWithdraw ? "SUCCESS" : "FAILED"));

        System.out.println("Balances after withdrawals:");
        System.out.println("  John's Savings: $" + String.format("%.2f", johnSavings.getBalance()));
        System.out.println("  Jane's Checking: $" + String.format("%.2f", janeChecking.getBalance()));
        System.out.println("  Bob's Premium: $" + String.format("%.2f", bobPremium.getBalance()));

        // Demonstrate transfers
        System.out.println("\n--- Transfer Operations ---");
        boolean transfer1 = bobPremium.transfer(johnSavings, 1000.0);
        boolean transfer2 = johnSavings.transfer(janeChecking, 500.0);

        System.out.println("Transfer results:");
        System.out.println("  Bob to John ($1000): " + (transfer1 ? "SUCCESS" : "FAILED"));
        System.out.println("  John to Jane ($500): " + (transfer2 ? "SUCCESS" : "FAILED"));

        System.out.println("Final balances after transfers:");
        System.out.println("  John's Savings: $" + String.format("%.2f", johnSavings.getBalance()));
        System.out.println("  Jane's Checking: $" + String.format("%.2f", janeChecking.getBalance()));
        System.out.println("  Bob's Premium: $" + String.format("%.2f", bobPremium.getBalance()));

        // Demonstrate interest calculation
        System.out.println("\n--- Interest Application ---");
        System.out.println("Interest rates:");
        System.out.println("  Savings: " + (AccountType.SAVINGS.getInterestRate() * 100) + "%");
        System.out.println("  Checking: " + (AccountType.CHECKING.getInterestRate() * 100) + "%");
        System.out.println("  Premium: " + (AccountType.PREMIUM.getInterestRate() * 100) + "%");

        bank.applyInterestToAllAccounts();

        System.out.println("Balances after interest application:");
        System.out.println("  John's Savings: $" + String.format("%.2f", johnSavings.getBalance()));
        System.out.println("  Jane's Checking: $" + String.format("%.2f", janeChecking.getBalance()));
        System.out.println("  Bob's Premium: $" + String.format("%.2f", bobPremium.getBalance()));

        // Demonstrate transaction history
        System.out.println("\n--- Transaction History ---");
        List<Transaction> johnTransactions = johnSavings.getTransactionHistory();
        System.out.println("John's transaction history (" + johnTransactions.size() + " transactions):");
        for (Transaction transaction : johnTransactions) {
            System.out.println("  " + transaction);
        }

        // Bank statistics
        System.out.println("\n--- Bank Statistics ---");
        System.out.println("Bank: " + bank);
        System.out.println("Total deposits: $" + String.format("%.2f", bank.getTotalDeposits()));

        // Demonstrate account types and their properties
        System.out.println("\n--- Account Type Features ---");
        for (AccountType type : AccountType.values()) {
            System.out.printf("%s: Interest %.2f%%, Overdraft Limit $%.2f, Fee $%.2f%n",
                type.getDisplayName(),
                type.getInterestRate() * 100,
                type.getOverdraftLimit(),
                type.getOverdraftFee());
        }

        // Demonstrate error handling
        System.out.println("\n--- Error Handling Demonstration ---");
        try {
            johnSavings.deposit(-100.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected error: " + e.getMessage());
        }

        try {
            johnSavings.withdraw(0.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected error: " + e.getMessage());
        }

        try {
            johnSavings.transfer(null, 100.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected error: " + e.getMessage());
        }

        System.out.println("\n========================================");
        System.out.println("Demonstration Complete!");
        System.out.println("========================================");
    }
}
