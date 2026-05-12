package com.projeckt.authapi.Exeption;

public class UserAlreadyExistsException extends RuntimeException {

    public UserAlreadyExistsException(String massage) {
        super(massage);
    }
}
