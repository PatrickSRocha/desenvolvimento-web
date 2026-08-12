package com.patrick.desenvolvimento_web.exception;

import org.springframework.http.HttpStatus;

public class ApiExceptions extends RuntimeException{
    
    private final HttpStatus httpStatus;

    public ApiExceptions(HttpStatus httpStatus, String message){
        super(message);
        this.httpStatus = httpStatus;
    }

    public HttpStatus getStatus() {
        return httpStatus;
    }
}
