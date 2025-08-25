package com.example.t1_final_project.controller.handler;

import com.example.t1_final_project.exception.LimitNotFoundException;
import com.example.t1_final_project.exception.NotEnoughLimitException;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;

@RestControllerAdvice
public class LimitExceptionHandler {

    @ExceptionHandler(LimitNotFoundException.class)
    public ResponseEntity<String> handleLimitNotFoundException(LimitNotFoundException e) {
        System.out.println("Error: " + e.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }

    @ExceptionHandler(NotEnoughLimitException.class)
    public ResponseEntity<String> handleNotEnoughLimitException(NotEnoughLimitException e) {
        System.out.println("Error: " + e.getMessage());
        return ResponseEntity.status(HttpStatus.PAYMENT_REQUIRED).body(e.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {
        String errMsg = e.getBindingResult()
            .getAllErrors()
            .stream()
            .map(DefaultMessageSourceResolvable::getDefaultMessage)
            .collect(Collectors.joining(", "));
        System.out.println("Error: " + errMsg);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errMsg);
    }
}
