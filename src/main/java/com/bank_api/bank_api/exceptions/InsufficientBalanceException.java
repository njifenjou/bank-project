package com.bank_api.bank_api.exceptions;

public class InsufficientBalanceException  extends RuntimeException {
    public InsufficientBalanceException(String error) {
        super(error);
    }
}
