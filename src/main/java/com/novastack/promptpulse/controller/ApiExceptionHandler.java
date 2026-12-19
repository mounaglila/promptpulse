package com.novastack.promptpulse.controller;

import java.util.Map;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleNotFoundOrInvalid(
        IllegalArgumentException ex
    ) {
        HttpStatus status = ex.getMessage() != null
            && ex.getMessage().contains("not found")
            ? HttpStatus.NOT_FOUND : HttpStatus.BAD_REQUEST;

        return ResponseEntity.status(status)
            .body(Map.of("error", ex.getMessage()));
    }
}