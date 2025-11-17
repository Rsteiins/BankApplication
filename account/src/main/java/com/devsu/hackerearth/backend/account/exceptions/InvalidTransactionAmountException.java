package com.devsu.hackerearth.backend.account.exceptions;

public class InvalidTransactionAmountException extends RuntimeException{
    public InvalidTransactionAmountException(String msg){
        super(msg);
    }
}
