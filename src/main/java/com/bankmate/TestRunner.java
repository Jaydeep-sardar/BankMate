package com.bankmate;

/**
 * Manual test runner for quick testing without JUnit setup
 * This class provides basic test functionality for demonstration purposes
 */
public class TestRunner {
    
    private static int testCount = 0;
    private static int passCount = 0;
    private static int failCount = 0;

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("BankMate Test Suite (Manual Runner)");
        System.out.println("========================================\n");

        // Run all test suites
        testBankAccountBasics();
        testBankAccountTransactions();
        testBankAccountInterest();
        testBankOperations();
        testTransactionHandling();
        testAccountTypes();
        testErrorConditions();

        // Print summary
        System.out.println("\n========================================");
        System.out.println("Test Summary");
        System.out.println("========================================");
        System.out.println("Total Tests: " + testCount);
        System.out.println("Passed: " + passCount);
        System.out.println("Failed: " + failCount);
        System.out.println("Success Rate: " + String.format("%.1f", (passCount * 100.0 / testCount)) + "%");
        
        if (failCount == 0) {
            System.out.println("\n*** ALL TESTS PASSED! ***");
        } else {
            System.out.println("\n*** " + failCount + " test(s) failed ***");
        }
    }

    private static void testBankAccountBasics() {
        System.out.println("--- Testing BankAccount Basics ---");

        // Test account creation
        test("Account creation with valid parameters", () -> {
            BankAccount account = new BankAccount("John Doe", AccountType.SAVINGS, 1000.0);
            return account.getAccountHolderName().equals("John Doe") &&
                   account.getAccountType() == AccountType.SAVINGS &&
                   account.getBalance() == 1000.0 &&
                   account.isActive();
        });

        // Test account number generation
        test("Account number generation", () -> {
            BankAccount account1 = new BankAccount("User1", AccountType.SAVINGS);
            BankAccount account2 = new BankAccount("User2", AccountType.CHECKING);
            return account1.getAccountNumber() != null &&
                   account2.getAccountNumber() != null &&
                   !account1.getAccountNumber().equals(account2.getAccountNumber());
        });

        // Test zero balance account
        test("Zero balance account creation", () -> {
            BankAccount account = new BankAccount("Zero User", AccountType.CHECKING);
            return account.getBalance() == 0.0 && account.getTransactionCount() == 0;
        });
    }

    private static void testBankAccountTransactions() {
        System.out.println("\n--- Testing BankAccount Transactions ---");

        // Test deposits
        test("Valid deposit operation", () -> {
            BankAccount account = new BankAccount("Test User", AccountType.SAVINGS, 500.0);
            account.deposit(250.0);
            return account.getBalance() == 750.0 && account.getTransactionCount() == 2;
        });

        // Test withdrawals
        test("Valid withdrawal operation", () -> {
            BankAccount account = new BankAccount("Test User", AccountType.CHECKING, 1000.0);
            boolean success = account.withdraw(300.0);
            return success && account.getBalance() == 700.0;
        });

        // Test insufficient funds
        test("Withdrawal with insufficient funds", () -> {
            BankAccount account = new BankAccount("Test User", AccountType.SAVINGS, 100.0);
            boolean success = account.withdraw(700.0); // Exceeds overdraft limit
            return !success && account.getBalance() == 100.0;
        });

        // Test transfers
        test("Valid transfer between accounts", () -> {
            BankAccount account1 = new BankAccount("User1", AccountType.SAVINGS, 1000.0);
            BankAccount account2 = new BankAccount("User2", AccountType.CHECKING, 500.0);
            boolean success = account1.transfer(account2, 200.0);
            return success && account1.getBalance() == 800.0 && account2.getBalance() == 700.0;
        });

        // Test overdraft with fee
        test("Overdraft with fee (checking account)", () -> {
            BankAccount account = new BankAccount("Test User", AccountType.CHECKING, 500.0);
            boolean success = account.withdraw(600.0);
            double expectedBalance = 500.0 - 600.0 - AccountType.CHECKING.getOverdraftFee();
            return success && Math.abs(account.getBalance() - expectedBalance) < 0.01;
        });
    }

    private static void testBankAccountInterest() {
        System.out.println("\n--- Testing Interest Calculations ---");

        // Test interest application
        test("Interest application to positive balance", () -> {
            BankAccount account = new BankAccount("Test User", AccountType.SAVINGS, 1000.0);
            double initialBalance = account.getBalance();
            account.applyInterest();
            double expectedInterest = initialBalance * AccountType.SAVINGS.getInterestRate();
            return Math.abs(account.getBalance() - (initialBalance + expectedInterest)) < 0.01;
        });

        // Test no interest on negative balance
        test("No interest on negative balance", () -> {
            BankAccount account = new BankAccount("Test User", AccountType.CHECKING, 500.0);
            account.withdraw(600.0); // Goes negative
            double negativeBalance = account.getBalance();
            int transactionCount = account.getTransactionCount();
            account.applyInterest();
            return account.getBalance() == negativeBalance && 
                   account.getTransactionCount() == transactionCount;
        });

        // Test different interest rates
        test("Different interest rates by account type", () -> {
            BankAccount savings = new BankAccount("User1", AccountType.SAVINGS, 1000.0);
            BankAccount premium = new BankAccount("User2", AccountType.PREMIUM, 1000.0);
            
            savings.applyInterest();
            premium.applyInterest();
            
            return premium.getBalance() > savings.getBalance(); // Premium has higher rate
        });
    }

    private static void testBankOperations() {
        System.out.println("\n--- Testing Bank Operations ---");

        // Test bank creation and account management
        test("Bank creation and account management", () -> {
            Bank bank = new Bank("Test Bank");
            BankAccount account1 = bank.createAccount("User1", AccountType.SAVINGS, 1000.0);
            BankAccount account2 = bank.createAccount("User2", AccountType.CHECKING, 500.0);
            
            return bank.getTotalAccountCount() == 2 &&
                   bank.getActiveAccountCount() == 2 &&
                   bank.getAccount(account1.getAccountNumber()) == account1;
        });

        // Test accounts by holder
        test("Get accounts by holder name", () -> {
            Bank bank = new Bank("Test Bank");
            bank.createAccount("John Doe", AccountType.SAVINGS, 1000.0);
            bank.createAccount("John Doe", AccountType.CHECKING, 500.0);
            bank.createAccount("Jane Smith", AccountType.PREMIUM, 2000.0);
            
            return bank.getAccountsByHolder("John Doe").size() == 2 &&
                   bank.getAccountsByHolder("Jane Smith").size() == 1;
        });

        // Test interest application to all accounts
        test("Apply interest to all accounts", () -> {
            Bank bank = new Bank("Test Bank");
            BankAccount account1 = bank.createAccount("User1", AccountType.SAVINGS, 1000.0);
            BankAccount account2 = bank.createAccount("User2", AccountType.PREMIUM, 1000.0);
            
            double balance1Before = account1.getBalance();
            double balance2Before = account2.getBalance();
            
            bank.applyInterestToAllAccounts();
            
            return account1.getBalance() > balance1Before && 
                   account2.getBalance() > balance2Before;
        });
    }

    private static void testTransactionHandling() {
        System.out.println("\n--- Testing Transaction Handling ---");

        // Test transaction creation
        test("Transaction object creation", () -> {
            Transaction transaction = new Transaction("TXN001", TransactionType.DEPOSIT, 
                                                    500.0, "Test deposit", 1500.0);
            return transaction.getTransactionId().equals("TXN001") &&
                   transaction.getType() == TransactionType.DEPOSIT &&
                   transaction.getAmount() == 500.0 &&
                   transaction.getBalanceAfter() == 1500.0;
        });

        // Test transaction history
        test("Transaction history tracking", () -> {
            BankAccount account = new BankAccount("Test User", AccountType.SAVINGS, 1000.0);
            account.deposit(200.0);
            account.withdraw(100.0);
            
            return account.getTransactionHistory().size() == 3 && // Initial + deposit + withdrawal
                   account.getTransactionCount() == 3;
        });

        // Test recent transactions
        test("Recent transactions retrieval", () -> {
            BankAccount account = new BankAccount("Test User", AccountType.SAVINGS, 1000.0);
            account.deposit(100.0);
            account.deposit(200.0);
            account.withdraw(50.0);
            
            var recentTransactions = account.getRecentTransactions(2);
            return recentTransactions.size() == 2 &&
                   recentTransactions.get(1).getType() == TransactionType.WITHDRAWAL;
        });
    }

    private static void testAccountTypes() {
        System.out.println("\n--- Testing Account Types ---");

        // Test account type properties
        test("Account type properties", () -> {
            return AccountType.SAVINGS.getInterestRate() == 0.02 &&
                   AccountType.CHECKING.getOverdraftLimit() == -500.0 &&
                   AccountType.PREMIUM.getOverdraftFee() == 0.0;
        });

        // Test transaction type enum
        test("Transaction type enum", () -> {
            return TransactionType.values().length == 6 &&
                   TransactionType.DEPOSIT.getDisplayName().equals("Deposit") &&
                   TransactionType.OVERDRAFT_FEE.toString().equals("Overdraft Fee");
        });
    }

    private static void testErrorConditions() {
        System.out.println("\n--- Testing Error Conditions ---");

        // Test invalid constructor parameters
        test("Invalid account creation parameters", () -> {
            try {
                new BankAccount(null, AccountType.SAVINGS, 100.0);
                return false; // Should have thrown exception
            } catch (IllegalArgumentException e) {
                return true;
            }
        });

        // Test invalid deposit amount
        test("Invalid deposit amount", () -> {
            try {
                BankAccount account = new BankAccount("Test User", AccountType.SAVINGS, 100.0);
                account.deposit(-50.0);
                return false; // Should have thrown exception
            } catch (IllegalArgumentException e) {
                return true;
            }
        });

        // Test invalid transfer
        test("Invalid transfer (same account)", () -> {
            try {
                BankAccount account = new BankAccount("Test User", AccountType.SAVINGS, 100.0);
                account.transfer(account, 50.0);
                return false; // Should have thrown exception
            } catch (IllegalArgumentException e) {
                return true;
            }
        });

        // Test closed account operations
        test("Operations on closed account", () -> {
            try {
                BankAccount account = new BankAccount("Test User", AccountType.SAVINGS, 100.0);
                account.withdraw(100.0);
                account.closeAccount();
                account.deposit(50.0);
                return false; // Should have thrown exception
            } catch (IllegalStateException e) {
                return true;
            }
        });
    }

    // Helper method to run individual tests
    private static void test(String testName, TestCase testCase) {
        testCount++;
        try {
            if (testCase.run()) {
                System.out.println("PASS " + testName);
                passCount++;
            } else {
                System.out.println("FAIL " + testName + " - FAILED");
                failCount++;
            }
        } catch (Exception e) {
            System.out.println("ERROR " + testName + " - ERROR: " + e.getMessage());
            failCount++;
        }
    }

    // Functional interface for test cases
    @FunctionalInterface
    private interface TestCase {
        boolean run() throws Exception;
    }
}
