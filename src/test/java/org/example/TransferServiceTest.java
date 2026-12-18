package org.example;

import org.example.exception.LackFundsException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TransferServiceTest {

    private final TransferService transferService = new TransferService();
    private Account from;
    private Account to;

    @BeforeEach
    void setUp() {
        from = new Account("1", BigDecimal.valueOf(1000));
        to = new Account("2", BigDecimal.valueOf(2000));
    }

    @Test
    void transfer_nullFrom_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> transferService.transfer(null, to, BigDecimal.TEN));
    }

    @Test
    void transfer_nullTo_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> transferService.transfer(from, null, BigDecimal.TEN));
    }

    @Test
    void transfer_nullAmount_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> transferService.transfer(from, to, null));
    }

    @Test
    void transfer_zeroAmount_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> transferService.transfer(from, to, BigDecimal.ZERO));
    }

    @Test
    void transfer_negativeAmount_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> transferService.transfer(from, to, BigDecimal.valueOf(-100)));
    }

    @Test
    void transfer_sameAccount_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> transferService.transfer(from, from, BigDecimal.TEN));
    }

    @Test
    void transfer_insufficientFunds_throwsAndLeavesBalancesUnchanged() {
        assertThrows(LackFundsException.class,
                () -> transferService.transfer(from, to, BigDecimal.valueOf(5000)));

        assertEquals(0, BigDecimal.valueOf(1000).compareTo(from.getBalance()));
        assertEquals(0, BigDecimal.valueOf(2000).compareTo(to.getBalance()));
    }

    @Test
    void transfer_validAmount_updatesBothBalances() {
        transferService.transfer(from, to, BigDecimal.valueOf(500));

        assertEquals(0, BigDecimal.valueOf(500).compareTo(from.getBalance()));
        assertEquals(0, BigDecimal.valueOf(2500).compareTo(to.getBalance()));
    }
}
