package com.bankmate;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test suite for TransactionType enum
 */
class TransactionTypeTest {

    @Test
    @DisplayName("Transaction Type Values - All enum values exist")
    void testTransactionTypeValues() {
        TransactionType[] types = TransactionType.values();
        assertEquals(6, types.length);
        
        assertEquals(TransactionType.DEPOSIT, types[0]);
        assertEquals(TransactionType.WITHDRAWAL, types[1]);
        assertEquals(TransactionType.TRANSFER_IN, types[2]);
        assertEquals(TransactionType.TRANSFER_OUT, types[3]);
        assertEquals(TransactionType.INTEREST, types[4]);
        assertEquals(TransactionType.OVERDRAFT_FEE, types[5]);
    }

    @Test
    @DisplayName("Display Names - Correct display names")
    void testDisplayNames() {
        assertEquals("Deposit", TransactionType.DEPOSIT.getDisplayName());
        assertEquals("Withdrawal", TransactionType.WITHDRAWAL.getDisplayName());
        assertEquals("Transfer In", TransactionType.TRANSFER_IN.getDisplayName());
        assertEquals("Transfer Out", TransactionType.TRANSFER_OUT.getDisplayName());
        assertEquals("Interest", TransactionType.INTEREST.getDisplayName());
        assertEquals("Overdraft Fee", TransactionType.OVERDRAFT_FEE.getDisplayName());
    }

    @Test
    @DisplayName("toString - Returns display name")
    void testToString() {
        assertEquals("Deposit", TransactionType.DEPOSIT.toString());
        assertEquals("Withdrawal", TransactionType.WITHDRAWAL.toString());
        assertEquals("Transfer In", TransactionType.TRANSFER_IN.toString());
        assertEquals("Transfer Out", TransactionType.TRANSFER_OUT.toString());
        assertEquals("Interest", TransactionType.INTEREST.toString());
        assertEquals("Overdraft Fee", TransactionType.OVERDRAFT_FEE.toString());
    }

    @Test
    @DisplayName("Enum comparison - valueOf works correctly")
    void testValueOf() {
        assertEquals(TransactionType.DEPOSIT, TransactionType.valueOf("DEPOSIT"));
        assertEquals(TransactionType.WITHDRAWAL, TransactionType.valueOf("WITHDRAWAL"));
        assertEquals(TransactionType.TRANSFER_IN, TransactionType.valueOf("TRANSFER_IN"));
        assertEquals(TransactionType.TRANSFER_OUT, TransactionType.valueOf("TRANSFER_OUT"));
        assertEquals(TransactionType.INTEREST, TransactionType.valueOf("INTEREST"));
        assertEquals(TransactionType.OVERDRAFT_FEE, TransactionType.valueOf("OVERDRAFT_FEE"));
    }

    @Test
    @DisplayName("Enum comparison - Invalid valueOf throws exception")
    void testInvalidValueOf() {
        assertThrows(IllegalArgumentException.class, () -> 
            TransactionType.valueOf("INVALID"));
    }
}
