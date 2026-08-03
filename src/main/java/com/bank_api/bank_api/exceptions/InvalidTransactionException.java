package com.bank_api.bank_api.exceptions;

public class InvalidTransactionException  extends RuntimeException {
    public InvalidTransactionException(String error) {
        super(error);
    }
}