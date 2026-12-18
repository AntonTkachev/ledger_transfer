package org.example.exception;

public class LackFundsException extends RuntimeException {
    public LackFundsException(String id) {
        super("Lack funds on account: " + id);
    }
}
