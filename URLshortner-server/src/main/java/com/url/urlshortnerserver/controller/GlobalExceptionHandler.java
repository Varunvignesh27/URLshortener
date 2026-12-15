package com.url.urlshortnerserver.controller;

import com.url.urlshortnerserver.dto.ErrorDetails;
import com.url.urlshortnerserver.exception.InvalidURLException;
import com.url.urlshortnerserver.exception.RateLimitExceededException;
import com.url.urlshortnerserver.exception.UrlNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    @Value("${app.base-url}")
    private String frontendUrl;

    private boolean isBrowserNavigation(HttpServletRequest request) {
        String mode = request.getHeader("Sec-Fetch-Mode");
        if (mode != null) {
            return mode.equals("navigate");
        }
        String accept = request.getHeader("Accept");
        return accept != null && accept.contains("text/html");
    }

    private ResponseEntity<?> buildError(HttpServletRequest request, HttpStatus status, String message) {
        if (isBrowserNavigation(request)) {
            String base = frontendUrl.endsWith("/") ? frontendUrl : frontendUrl + "/";
            URI target = URI.create(base + "error?status=" + status.value()
                    + "&message=" + URLEncoder.encode(message, StandardCharsets.UTF_8));
            return ResponseEntity.status(HttpStatus.FOUND).location(target).build();
        }
        return ResponseEntity.status(status).body(Map.of("message", message));
    }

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

    @ExceptionHandler(RateLimitExceededException.class)
    public ResponseEntity<?> handleRateLimitExceededException(Exception ex, WebRequest request){
        ErrorDetails error = new ErrorDetails(new Date(),request.getDescription(false),ex.getMessage());
        return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS)
                .body(error);
    }
}
