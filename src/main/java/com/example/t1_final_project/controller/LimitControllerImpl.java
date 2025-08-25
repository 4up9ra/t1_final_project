package com.example.t1_final_project.controller;

import com.example.t1_final_project.dto.LimitDto;
import com.example.t1_final_project.dto.PaymentRequestDto;
import com.example.t1_final_project.service.LimitService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class LimitControllerImpl implements LimitController {

    private final LimitService limitService;

    @Override
    public ResponseEntity<List<LimitDto>> findAll() {
        return ResponseEntity.ok(limitService.findAll());
    }

    @Override
    public ResponseEntity<LimitDto> pay(PaymentRequestDto paymentRequestDto) {
        return ResponseEntity.ok(limitService.pay(paymentRequestDto));
    }
}
