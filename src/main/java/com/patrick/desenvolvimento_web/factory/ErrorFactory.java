package com.patrick.desenvolvimento_web.factory;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import com.patrick.desenvolvimento_web.dto.response.ErrorResponse;

import jakarta.servlet.http.HttpServletRequest;

@Component
public class ErrorFactory {
    
    public ErrorResponse createError(HttpStatus status, String message, HttpServletRequest request){
        return new ErrorResponse(
            LocalDateTime.now(),
            status.value(),
            status.getReasonPhrase(),
            message,
            request.getRequestURI());
    }

}
