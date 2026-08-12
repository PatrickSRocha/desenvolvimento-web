package com.patrick.desenvolvimento_web.exception;

import org.springframework.http.HttpStatus;

public class ConflictException extends ApiExceptions{
    public ConflictException(String message) {
        super(HttpStatus.CONFLICT, message);
    }
}
