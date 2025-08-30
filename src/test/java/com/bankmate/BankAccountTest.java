package com.bankmate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

/**
 * Comprehensive test suite for BankAccount class
 * Tests all major functionality with multiple test cases per method
 */
class BankAccountTest {

    private BankAccount savingsAccount;
    private BankAccount checkingAccount;
    private BankAccount premiumAccount;

    @BeforeEach
    void setUp() {
        savingsAccount = new BankAccount("John Doe", AccountType.SAVINGS, 1000.0);
        checkingAccount = new BankAccount("Jane Smith", AccountType.CHECKING, 500.0);
        premiumAccount = new BankAccount("Bob Johnson", AccountType.PREMIUM, 2000.0);
    }

    // Constructor Tests
    @Test
    @DisplayName("Constructor - Valid account creation with initial balance")
    void testConstructorWithInitialBalance() {
        BankAccount account = new BankAccount("Alice Brown", AccountType.SAVINGS, 1500.0);
        
        assertEquals("Alice Brown", account.getAccountHolderName());
        assertEquals(AccountType.SAVINGS, account.getAccountType());
        assertEquals(1500.0, account.getBalance(), 0.01);
        assertTrue(account.isActive());
        assertEquals(1, account.getTransactionCount()); // Initial deposit transaction
    }

    @Test
    @DisplayName("Constructor - Valid account creation without initial balance")
    void testConstructorWithoutInitialBalance() {
        BankAccount account = new BankAccount("Charlie Green", AccountType.CHECKING);
        
        assertEquals("Charlie Green", account.getAccountHolderName());
        assertEquals(AccountType.CHECKING, account.getAccountType());
        assertEquals(0.0, account.getBalance(), 0.01);
        assertTrue(account.isActive());
        assertEquals(0, account.getTransactionCount()); // No transactions
    }

    @Test
    @DisplayName("Constructor - Null account holder name throws exception")
    void testConstructorNullName() {
        assertThrows(IllegalArgumentException.class, () -> 
            new BankAccount(null, AccountType.SAVINGS, 100.0));
    }

    @Test
    @DisplayName("Constructor - Empty account holder name throws exception")
    void testConstructorEmptyName() {
        assertThrows(IllegalArgumentException.class, () -> 
            new BankAccount("   ", AccountType.SAVINGS, 100.0));
    }

    @Test
    @DisplayName("Constructor - Null account type throws exception")
    void testConstructorNullAccountType() {
        assertThrows(IllegalArgumentException.class, () -> 
            new BankAccount("John Doe", null, 100.0));
    }

    @Test
    @DisplayName("Constructor - Negative initial balance throws exception")
    void testConstructorNegativeBalance() {
        assertThrows(IllegalArgumentException.class, () -> 
            new BankAccount("John Doe", AccountType.SAVINGS, -100.0));
    }

    // Deposit Tests
    @Test
    @DisplayName("Deposit - Valid deposit increases balance")
    void testValidDeposit() {
        double initialBalance = savingsAccount.getBalance();
        double depositAmount = 250.0;
        
        savingsAccount.deposit(depositAmount);
        
        assertEquals(initialBalance + depositAmount, savingsAccount.getBalance(), 0.01);
        assertEquals(2, savingsAccount.getTransactionCount()); // Initial + deposit
    }

    @Test
    @DisplayName("Deposit - Multiple deposits accumulate correctly")
    void testMultipleDeposits() {
        double initialBalance = savingsAccount.getBalance();
        
        savingsAccount.deposit(100.0);
        savingsAccount.deposit(200.0);
        savingsAccount.deposit(50.0);
        
        assertEquals(initialBalance + 350.0, savingsAccount.getBalance(), 0.01);
        assertEquals(4, savingsAccount.getTransactionCount());
    }

    @Test
    @DisplayName("Deposit - Zero amount throws exception")
    void testDepositZeroAmount() {
        assertThrows(IllegalArgumentException.class, () -> 
            savingsAccount.deposit(0.0));
    }

    @Test
    @DisplayName("Deposit - Negative amount throws exception")
    void testDepositNegativeAmount() {
        assertThrows(IllegalArgumentException.class, () -> 
            savingsAccount.deposit(-50.0));
    }

    @Test
    @DisplayName("Deposit - Deposit to inactive account throws exception")
    void testDepositToInactiveAccount() {
        savingsAccount.withdraw(1000.0); // Empty the account
        savingsAccount.closeAccount();
        
        assertThrows(IllegalStateException.class, () -> 
            savingsAccount.deposit(100.0));
    }

    // Withdrawal Tests
    @Test
    @DisplayName("Withdrawal - Valid withdrawal decreases balance")
    void testValidWithdrawal() {
        double initialBalance = savingsAccount.getBalance();
        double withdrawalAmount = 300.0;
        
        boolean success = savingsAccount.withdraw(withdrawalAmount);
        
        assertTrue(success);
        assertEquals(initialBalance - withdrawalAmount, savingsAccount.getBalance(), 0.01);
        assertEquals(2, savingsAccount.getTransactionCount());
    }

    @Test
    @DisplayName("Withdrawal - Withdrawal exceeding overdraft limit fails")
    void testWithdrawalExceedingLimit() {
        // Savings account has overdraft limit of 500, current balance 1000
        boolean success = savingsAccount.withdraw(1600.0); // Would result in -600
        
        assertFalse(success);
        assertEquals(1000.0, savingsAccount.getBalance(), 0.01); // Balance unchanged
        assertEquals(1, savingsAccount.getTransactionCount()); // No new transaction
    }

    @Test
    @DisplayName("Withdrawal - Overdraft triggers fee for checking account")
    void testOverdraftFee() {
        // Checking account allows overdraft with fee
        double initialBalance = checkingAccount.getBalance(); // 500
        boolean success = checkingAccount.withdraw(600.0); // Goes to -100, then -135 with fee
        
        assertTrue(success);
        double expectedBalance = initialBalance - 600.0 - AccountType.CHECKING.getOverdraftFee();
        assertEquals(expectedBalance, checkingAccount.getBalance(), 0.01);
        assertEquals(3, checkingAccount.getTransactionCount()); // Initial + withdrawal + fee
    }

    @Test
    @DisplayName("Withdrawal - Zero amount throws exception")
    void testWithdrawZeroAmount() {
        assertThrows(IllegalArgumentException.class, () -> 
            savingsAccount.withdraw(0.0));
    }

    @Test
    @DisplayName("Withdrawal - Negative amount throws exception")
    void testWithdrawNegativeAmount() {
        assertThrows(IllegalArgumentException.class, () -> 
            savingsAccount.withdraw(-100.0));
    }

    // Transfer Tests
    @Test
    @DisplayName("Transfer - Valid transfer between accounts")
    void testValidTransfer() {
        double sourceInitial = savingsAccount.getBalance(); // 1000
        double targetInitial = checkingAccount.getBalance(); // 500
        double transferAmount = 200.0;
        
        boolean success = savingsAccount.transfer(checkingAccount, transferAmount);
        
        assertTrue(success);
        assertEquals(sourceInitial - transferAmount, savingsAccount.getBalance(), 0.01);
        assertEquals(targetInitial + transferAmount, checkingAccount.getBalance(), 0.01);
        assertEquals(2, savingsAccount.getTransactionCount());
        assertEquals(2, checkingAccount.getTransactionCount());
    }

    @Test
    @DisplayName("Transfer - Transfer exceeding overdraft limit fails")
    void testTransferExceedingLimit() {
        double sourceInitial = savingsAccount.getBalance();
        double targetInitial = checkingAccount.getBalance();
        
        boolean success = savingsAccount.transfer(checkingAccount, 1600.0); // Exceeds limit
        
        assertFalse(success);
        assertEquals(sourceInitial, savingsAccount.getBalance(), 0.01);
        assertEquals(targetInitial, checkingAccount.getBalance(), 0.01);
    }

    @Test
    @DisplayName("Transfer - Transfer to null account throws exception")
    void testTransferToNullAccount() {
        assertThrows(IllegalArgumentException.class, () -> 
            savingsAccount.transfer(null, 100.0));
    }

    @Test
    @DisplayName("Transfer - Transfer to same account throws exception")
    void testTransferToSameAccount() {
        assertThrows(IllegalArgumentException.class, () -> 
            savingsAccount.transfer(savingsAccount, 100.0));
    }

    @Test
    @DisplayName("Transfer - Transfer with overdraft triggers fee")
    void testTransferWithOverdraftFee() {
        // Transfer from checking that will cause overdraft
        double transferAmount = 600.0;
        boolean success = checkingAccount.transfer(savingsAccount, transferAmount);
        
        assertTrue(success);
        double expectedBalance = 500.0 - transferAmount - AccountType.CHECKING.getOverdraftFee();
        assertEquals(expectedBalance, checkingAccount.getBalance(), 0.01);
    }

    // Interest Tests
    @Test
    @DisplayName("Interest - Apply interest to positive balance")
    void testApplyInterestPositiveBalance() {
        double initialBalance = savingsAccount.getBalance(); // 1000
        double expectedInterest = initialBalance * AccountType.SAVINGS.getInterestRate(); // 2%
        
        savingsAccount.applyInterest();
        
        assertEquals(initialBalance + expectedInterest, savingsAccount.getBalance(), 0.01);
        assertEquals(2, savingsAccount.getTransactionCount());
    }

    @Test
    @DisplayName("Interest - No interest applied to zero balance")
    void testApplyInterestZeroBalance() {
        BankAccount zeroAccount = new BankAccount("Zero User", AccountType.SAVINGS);
        
        zeroAccount.applyInterest();
        
        assertEquals(0.0, zeroAccount.getBalance(), 0.01);
        assertEquals(0, zeroAccount.getTransactionCount());
    }

    @Test
    @DisplayName("Interest - No interest applied to negative balance")
    void testApplyInterestNegativeBalance() {
        // Create account with overdraft
        checkingAccount.withdraw(600.0); // Goes negative with fee
        double negativeBalance = checkingAccount.getBalance();
        int transactionCount = checkingAccount.getTransactionCount();
        
        checkingAccount.applyInterest();
        
        assertEquals(negativeBalance, checkingAccount.getBalance(), 0.01); // No change
        assertEquals(transactionCount, checkingAccount.getTransactionCount()); // No new transaction
    }

    @Test
    @DisplayName("Interest - Different rates for different account types")
    void testInterestRatesByAccountType() {
        savingsAccount.applyInterest();
        checkingAccount.applyInterest();
        premiumAccount.applyInterest();
        
        // Verify different interest rates were applied
        double savingsInterest = 1000.0 * AccountType.SAVINGS.getInterestRate();
        double checkingInterest = 500.0 * AccountType.CHECKING.getInterestRate();
        double premiumInterest = 2000.0 * AccountType.PREMIUM.getInterestRate();
        
        assertEquals(1000.0 + savingsInterest, savingsAccount.getBalance(), 0.01);
        assertEquals(500.0 + checkingInterest, checkingAccount.getBalance(), 0.01);
        assertEquals(2000.0 + premiumInterest, premiumAccount.getBalance(), 0.01);
    }

    @Test
    @DisplayName("Interest - Cannot apply interest to inactive account")
    void testApplyInterestInactiveAccount() {
        savingsAccount.withdraw(1000.0);
        savingsAccount.closeAccount();
        
        assertThrows(IllegalStateException.class, () -> 
            savingsAccount.applyInterest());
    }

    // Account Management Tests
    @Test
    @DisplayName("Close Account - Successfully close account with zero balance")
    void testCloseAccountZeroBalance() {
        savingsAccount.withdraw(1000.0); // Empty the account
        
        assertDoesNotThrow(() -> savingsAccount.closeAccount());
        assertFalse(savingsAccount.isActive());
    }

    @Test
    @DisplayName("Close Account - Cannot close account with positive balance")
    void testCloseAccountPositiveBalance() {
        assertThrows(IllegalStateException.class, () -> 
            savingsAccount.closeAccount());
        assertTrue(savingsAccount.isActive());
    }

    @Test
    @DisplayName("Close Account - Cannot close account with negative balance")
    void testCloseAccountNegativeBalance() {
        checkingAccount.withdraw(600.0); // Creates negative balance
        
        assertThrows(IllegalStateException.class, () -> 
            checkingAccount.closeAccount());
        assertTrue(checkingAccount.isActive());
    }

    @Test
    @DisplayName("Account Info - Verify account number generation")
    void testAccountNumberGeneration() {
        BankAccount account1 = new BankAccount("User1", AccountType.SAVINGS);
        BankAccount account2 = new BankAccount("User2", AccountType.CHECKING);
        
        assertNotNull(account1.getAccountNumber());
        assertNotNull(account2.getAccountNumber());
        assertNotEquals(account1.getAccountNumber(), account2.getAccountNumber());
        assertTrue(account1.getAccountNumber().startsWith("ACC"));
    }

    @Test
    @DisplayName("Account Info - Verify toString format")
    void testToStringFormat() {
        String accountString = savingsAccount.toString();
        
        assertTrue(accountString.contains(savingsAccount.getAccountNumber()));
        assertTrue(accountString.contains("John Doe"));
        assertTrue(accountString.contains("Savings"));
        assertTrue(accountString.contains("1000.00"));
        assertTrue(accountString.contains("ACTIVE"));
    }

    // Transaction History Tests
    @Test
    @DisplayName("Transaction History - Get all transactions")
    void testGetAllTransactionHistory() {
        savingsAccount.deposit(100.0);
        savingsAccount.withdraw(50.0);
        
        assertEquals(3, savingsAccount.getTransactionHistory().size());
        assertEquals(3, savingsAccount.getTransactionCount());
    }

    @Test
    @DisplayName("Transaction History - Get transaction range")
    void testGetTransactionHistoryRange() {
        savingsAccount.deposit(100.0);
        savingsAccount.withdraw(50.0);
        savingsAccount.deposit(25.0);
        
        var transactions = savingsAccount.getTransactionHistory(1, 3);
        assertEquals(2, transactions.size());
        assertEquals(TransactionType.DEPOSIT, transactions.get(0).getType());
        assertEquals(TransactionType.WITHDRAWAL, transactions.get(1).getType());
    }

    @Test
    @DisplayName("Transaction History - Get recent transactions")
    void testGetRecentTransactions() {
        savingsAccount.deposit(100.0);
        savingsAccount.withdraw(50.0);
        savingsAccount.deposit(25.0);
        
        var recentTransactions = savingsAccount.getRecentTransactions(2);
        assertEquals(2, recentTransactions.size());
        assertEquals(TransactionType.WITHDRAWAL, recentTransactions.get(0).getType());
        assertEquals(TransactionType.DEPOSIT, recentTransactions.get(1).getType());
    }

    @Test
    @DisplayName("Transaction History - Invalid range throws exception")
    void testGetTransactionHistoryInvalidRange() {
        assertThrows(IndexOutOfBoundsException.class, () -> 
            savingsAccount.getTransactionHistory(-1, 1));
        assertThrows(IndexOutOfBoundsException.class, () -> 
            savingsAccount.getTransactionHistory(0, 10));
        assertThrows(IndexOutOfBoundsException.class, () -> 
            savingsAccount.getTransactionHistory(2, 1));
    }

    @Test
    @DisplayName("Transaction History - Negative count throws exception")
    void testGetRecentTransactionsNegativeCount() {
        assertThrows(IllegalArgumentException.class, () -> 
            savingsAccount.getRecentTransactions(-1));
    }
}
