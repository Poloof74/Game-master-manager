package com.example.FinalProject.GlobalExceptionHandler;

public class UnauthorizedAccessException extends RuntimeException {
        public UnauthorizedAccessException(String message) {
            super(message);
        }
    }

