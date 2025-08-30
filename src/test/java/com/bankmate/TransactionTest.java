package com.bankmate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDateTime;

/**
 * Test suite for Transaction class
 */
class TransactionTest {

    private Transaction depositTransaction;
    private Transaction withdrawalTransaction;

    @BeforeEach
    void setUp() {
        depositTransaction = new Transaction("TXN001", TransactionType.DEPOSIT, 500.0, "Cash deposit", 1500.0);
        withdrawalTransaction = new Transaction("TXN002", TransactionType.WITHDRAWAL, 200.0, "ATM withdrawal", 1300.0);
    }

    @Test
    @DisplayName("Constructor - Valid transaction creation")
    void testValidTransactionCreation() {
        String id = "TXN003";
        TransactionType type = TransactionType.TRANSFER_IN;
        double amount = 750.0;
        String description = "Transfer from savings";
        double balance = 2050.0;

        Transaction transaction = new Transaction(id, type, amount, description, balance);

        assertEquals(id, transaction.getTransactionId());
        assertEquals(type, transaction.getType());
        assertEquals(amount, transaction.getAmount(), 0.01);
        assertEquals(description, transaction.getDescription());
        assertEquals(balance, transaction.getBalanceAfter(), 0.01);
        assertNotNull(transaction.getTimestamp());
    }

    @Test
    @DisplayName("Constructor - Timestamp is automatically set")
    void testTimestampAutoSet() {
        LocalDateTime before = LocalDateTime.now();
        Transaction transaction = new Transaction("TXN004", TransactionType.INTEREST, 25.0, "Monthly interest", 1025.0);
        LocalDateTime after = LocalDateTime.now();

        LocalDateTime transactionTime = transaction.getTimestamp();
        assertTrue(transactionTime.isEqual(before) || transactionTime.isAfter(before));
        assertTrue(transactionTime.isEqual(after) || transactionTime.isBefore(after));
    }

    @Test
    @DisplayName("Getters - All getters return correct values")
    void testGetters() {
        assertEquals("TXN001", depositTransaction.getTransactionId());
        assertEquals(TransactionType.DEPOSIT, depositTransaction.getType());
        assertEquals(500.0, depositTransaction.getAmount(), 0.01);
        assertEquals("Cash deposit", depositTransaction.getDescription());
        assertEquals(1500.0, depositTransaction.getBalanceAfter(), 0.01);
        assertNotNull(depositTransaction.getTimestamp());
    }

    @Test
    @DisplayName("toString - Proper format for deposit")
    void testToStringDeposit() {
        String transactionString = depositTransaction.toString();
        
        assertTrue(transactionString.contains("Deposit"));
        assertTrue(transactionString.contains("500.00"));
        assertTrue(transactionString.contains("Cash deposit"));
        assertTrue(transactionString.contains("1500.00"));
    }

    @Test
    @DisplayName("toString - Proper format for withdrawal")
    void testToStringWithdrawal() {
        String transactionString = withdrawalTransaction.toString();
        
        assertTrue(transactionString.contains("Withdrawal"));
        assertTrue(transactionString.contains("200.00"));
        assertTrue(transactionString.contains("ATM withdrawal"));
        assertTrue(transactionString.contains("1300.00"));
    }

    @Test
    @DisplayName("Different Transaction Types - All types work correctly")
    void testDifferentTransactionTypes() {
        Transaction[] transactions = {
            new Transaction("T1", TransactionType.DEPOSIT, 100.0, "Deposit", 100.0),
            new Transaction("T2", TransactionType.WITHDRAWAL, 50.0, "Withdrawal", 50.0),
            new Transaction("T3", TransactionType.TRANSFER_IN, 200.0, "Transfer In", 250.0),
            new Transaction("T4", TransactionType.TRANSFER_OUT, 75.0, "Transfer Out", 175.0),
            new Transaction("T5", TransactionType.INTEREST, 5.0, "Interest", 180.0),
            new Transaction("T6", TransactionType.OVERDRAFT_FEE, 25.0, "Overdraft Fee", 155.0)
        };

        for (int i = 0; i < transactions.length; i++) {
            assertNotNull(transactions[i]);
            assertEquals("T" + (i + 1), transactions[i].getTransactionId());
            assertNotNull(transactions[i].getType());
        }
    }

    @Test
    @DisplayName("Amount precision - Handles decimal amounts correctly")
    void testAmountPrecision() {
        Transaction transaction = new Transaction("TXN007", TransactionType.DEPOSIT, 123.456, "Precise amount", 123.456);
        assertEquals(123.456, transaction.getAmount(), 0.001);
        assertEquals(123.456, transaction.getBalanceAfter(), 0.001);
    }

    @Test
    @DisplayName("Zero amount transaction")
    void testZeroAmount() {
        Transaction transaction = new Transaction("TXN008", TransactionType.INTEREST, 0.0, "No interest", 1000.0);
        assertEquals(0.0, transaction.getAmount(), 0.01);
    }

    @Test
    @DisplayName("Large amount transaction")
    void testLargeAmount() {
        double largeAmount = 1_000_000.00;
        Transaction transaction = new Transaction("TXN009", TransactionType.DEPOSIT, largeAmount, "Large deposit", largeAmount);
        assertEquals(largeAmount, transaction.getAmount(), 0.01);
    }

    @Test
    @DisplayName("Special characters in description")
    void testSpecialCharactersInDescription() {
        String specialDescription = "Transfer to John's Account - Ref#123456 (2024)";
        Transaction transaction = new Transaction("TXN010", TransactionType.TRANSFER_OUT, 500.0, specialDescription, 500.0);
        assertEquals(specialDescription, transaction.getDescription());
    }
}
