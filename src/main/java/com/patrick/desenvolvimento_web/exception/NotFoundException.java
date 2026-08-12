package com.patrick.desenvolvimento_web.exception;

import org.springframework.http.HttpStatus;

public class NotFoundException extends ApiExceptions{
    public NotFoundException(String message){
        super(HttpStatus.NOT_FOUND, message);
    }
}
