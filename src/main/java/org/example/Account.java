package org.example;

import org.example.exception.LackFundsException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;

public class Account {

    private static final Logger log = LoggerFactory.getLogger(Account.class);

    public final String id;
    private BigDecimal balance;

    public Account(String id, BigDecimal balance) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Account id must not be null or blank");
        }
        if (balance == null) {
            throw new IllegalArgumentException("Initial balance must not be null");
        }
        if (balance.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Initial balance must not be negative: " + balance);
        }
        this.id = id;
        this.balance = balance;
        log.info("Account created: id={}, balance={}", id, balance);
    }

    public String getId() {
        return id;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void withdraw(BigDecimal amount) {
        validateAmount(amount);
        if (balance.compareTo(amount) < 0) {
            log.warn("Withdraw rejected for account {}: balance={} amount={}", id, balance, amount);
            throw new LackFundsException(id);
        }
        balance = balance.subtract(amount);
        log.info("Withdraw from account {}: amount={}, newBalance={}", id, amount, balance);
    }

    public void deposit(BigDecimal amount) {
        validateAmount(amount);
        balance = balance.add(amount);
        log.info("Deposit to account {}: amount={}, newBalance={}", id, amount, balance);
    }

    private void validateAmount(BigDecimal amount) {
        if (amount == null) {
            throw new IllegalArgumentException("Amount must not be null");
        }
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be positive: " + amount);
        }
    }
}
