package com.spm.reelTime.exceptions;

public class InvalidLogin extends RuntimeException {
    public InvalidLogin(String message) {
        super(message);
    }
}
