package com.example.CodePulse.exception;

public class AccountDisabledException extends RuntimeException{

    public AccountDisabledException(String message){
        super(message);
    }
}
