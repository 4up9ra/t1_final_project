package com.example.t1_final_project.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class PaymentRequestDto {

    @NotNull(message = "clientId can not be null or empty")
    private Long clientId;
    @NotNull(message = "amount can not be null or empty")
    private BigDecimal amount;
}
