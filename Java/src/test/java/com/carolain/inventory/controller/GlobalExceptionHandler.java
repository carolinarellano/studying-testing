package com.carolain.inventory.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleLogicError(IllegalArgumentException ex) {
        // Atrapamos el error y devolvemos un 400 Bad Request con el mensaje
        return ResponseEntity.badRequest().body(ex.getMessage());
    }
}