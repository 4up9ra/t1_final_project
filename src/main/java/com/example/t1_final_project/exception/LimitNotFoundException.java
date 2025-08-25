package com.example.t1_final_project.exception;

public class LimitNotFoundException extends RuntimeException {
    public LimitNotFoundException(String message) {
        super(message);
    }
}
