package com.url.urlshortnerserver.controller;

import com.url.urlshortnerserver.dto.ErrorDetails;
import com.url.urlshortnerserver.exception.InvalidURLException;
import com.url.urlshortnerserver.exception.UrlNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.util.Date;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleGlobalException(Exception ex, WebRequest request){
        ErrorDetails error = new ErrorDetails(new Date(),request.getDescription(false),ex.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(error);
    }

    @ExceptionHandler(UrlNotFoundException.class)
    public ResponseEntity<?> handleUrlNotFoundException(Exception ex, WebRequest request){
        ErrorDetails error = new ErrorDetails(new Date(),request.getDescription(false),ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(error);
    }

    @ExceptionHandler(InvalidURLException.class)
    public ResponseEntity<?> handleInvalidURLException(Exception ex, WebRequest request){
        ErrorDetails error = new ErrorDetails(new Date(),request.getDescription(false),ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(error);
    }
}
