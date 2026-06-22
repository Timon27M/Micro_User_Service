package org.example.microuserservice.exceptions;

public class AccountAlreadyConfirmedException extends RuntimeException {
    public AccountAlreadyConfirmedException(String email) {
        super("Account with email " + email + " is already confirmed");
    }
}
