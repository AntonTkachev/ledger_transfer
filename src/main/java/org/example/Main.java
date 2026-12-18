package org.example;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {

        Account first_account = new Account("1", new BigDecimal(1000));
        Account second_account = new Account("2", new BigDecimal(2000));

        TransferService transferService = new TransferService();

        transferService.transfer(first_account, second_account, new BigDecimal(500));

        System.out.println("first_account = " + first_account.getBalance());
        System.out.println("second_account = " + second_account.getBalance());
    }
}