package com.projeckt.authapi.Exeption;

public class InvalidCredentialsException extends RuntimeException {

    public InvalidCredentialsException(String massage) {
        super(massage);
    }
}
