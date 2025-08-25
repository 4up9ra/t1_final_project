package com.example.t1_final_project.exception;

public class NotEnoughLimitException extends RuntimeException {
    public NotEnoughLimitException(String message) {
        super(message);
    }
}
