package com.patrick.desenvolvimento_web.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.patrick.desenvolvimento_web.dto.response.ErrorResponse;
import com.patrick.desenvolvimento_web.factory.ErrorFactory;

import jakarta.servlet.http.HttpServletRequest;

@ControllerAdvice
public class GlobalException {
   
    private final ErrorFactory errorFactory;

    public GlobalException(ErrorFactory errorFactory){
        this.errorFactory = errorFactory;
    }

    private ResponseEntity<ErrorResponse> errorBody(HttpStatus status, String message, HttpServletRequest request) {
        ErrorResponse error = errorFactory.createError(status, message, request);
        return ResponseEntity
            .status(status)
            .body(error);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> InternalError(Exception exception, HttpServletRequest request) {
        return errorBody(
            HttpStatus.INTERNAL_SERVER_ERROR, 
            "Error interno do sistema.", 
            request);
    }

    @ExceptionHandler()
    public ResponseEntity<ErrorResponse> validationError(MethodArgumentNotValidException exception, HttpServletRequest request) {
        String message = exception.getBindingResult()
            .getFieldErrors()
            .stream()
            .map(error -> error.getDefaultMessage())
            .findFirst()
            .orElse("Erro de validação.");

        return errorBody(
            HttpStatus.BAD_REQUEST, 
            message, 
            request);
    }

    @ExceptionHandler(ApiExceptions.class)
    public ResponseEntity<ErrorResponse> apiException(ApiExceptions exception, HttpServletRequest request) {
        return errorBody(
            exception.getStatus(), 
            exception.getMessage(), 
            request);
    }
}
