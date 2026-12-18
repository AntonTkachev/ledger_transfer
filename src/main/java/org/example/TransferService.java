package org.example;

import org.example.exception.LackFundsException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;

public class TransferService {

    private static final Logger log = LoggerFactory.getLogger(TransferService.class);

    public void transfer(Account from, Account to, BigDecimal amount) {
        if (from == null) {
            throw new IllegalArgumentException("Source account must not be null");
        }
        if (to == null) {
            throw new IllegalArgumentException("Destination account must not be null");
        }
        if (amount == null) {
            throw new IllegalArgumentException("Amount must not be null");
        }
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            log.warn("Transfer rejected: non-positive amount={}", amount);
            throw new IllegalArgumentException("Amount must be positive: " + amount);
        }
        if (from.getId().equals(to.getId())) {
            throw new IllegalArgumentException("Source and destination accounts must differ: " + from.getId());
        }
        if (from.getBalance().compareTo(amount) < 0) {
            log.warn("Transfer rejected: insufficient funds on account {} (balance={}, amount={})",
                    from.getId(), from.getBalance(), amount);
            throw new LackFundsException(from.getId());
        }

        log.info("Transfer started: from={}, to={}, amount={}", from.getId(), to.getId(), amount);
        from.withdraw(amount);
        to.deposit(amount);
        log.info("Transfer completed: from={}, to={}, amount={}", from.getId(), to.getId(), amount);
    }
}
