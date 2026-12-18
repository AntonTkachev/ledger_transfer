package org.example;

import org.example.exception.LackFundsException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class AccountTest {

    @Test
    void constructor_nullId_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> new Account(null, BigDecimal.TEN));
    }

    @Test
    void constructor_blankId_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> new Account("   ", BigDecimal.TEN));
    }

    @Test
    void constructor_nullBalance_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> new Account("1", null));
    }

    @Test
    void constructor_negativeBalance_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> new Account("1", BigDecimal.valueOf(-1)));
    }

    @Test
    void constructor_zeroBalance_isAllowed() {
        Account account = new Account("1", BigDecimal.ZERO);
        assertEquals(0, BigDecimal.ZERO.compareTo(account.getBalance()));
    }

    @Test
    void withdraw_nullAmount_throws() {
        Account account = new Account("1", BigDecimal.TEN);
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(null));
    }

    @Test
    void withdraw_zeroAmount_throws() {
        Account account = new Account("1", BigDecimal.TEN);
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(BigDecimal.ZERO));
    }

    @Test
    void withdraw_negativeAmount_throws() {
        Account account = new Account("1", BigDecimal.TEN);
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(BigDecimal.valueOf(-5)));
    }

    @Test
    void withdraw_moreThanBalance_throwsLackFunds() {
        Account account = new Account("1", BigDecimal.TEN);
        assertThrows(LackFundsException.class, () -> account.withdraw(BigDecimal.valueOf(20)));
    }

    @Test
    void withdraw_validAmount_decreasesBalance() {
        Account account = new Account("1", BigDecimal.TEN);
        account.withdraw(BigDecimal.valueOf(4));
        assertEquals(0, BigDecimal.valueOf(6).compareTo(account.getBalance()));
    }

    @Test
    void deposit_nullAmount_throws() {
        Account account = new Account("1", BigDecimal.TEN);
        assertThrows(IllegalArgumentException.class, () -> account.deposit(null));
    }

    @Test
    void deposit_zeroAmount_throws() {
        Account account = new Account("1", BigDecimal.TEN);
        assertThrows(IllegalArgumentException.class, () -> account.deposit(BigDecimal.ZERO));
    }

    @Test
    void deposit_negativeAmount_throws() {
        Account account = new Account("1", BigDecimal.TEN);
        assertThrows(IllegalArgumentException.class, () -> account.deposit(BigDecimal.valueOf(-5)));
    }

    @Test
    void deposit_validAmount_increasesBalance() {
        Account account = new Account("1", BigDecimal.TEN);
        account.deposit(BigDecimal.valueOf(5));
        assertEquals(0, BigDecimal.valueOf(15).compareTo(account.getBalance()));
    }
}
