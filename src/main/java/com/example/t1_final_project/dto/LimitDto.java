package com.example.t1_final_project.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class LimitDto {

    private Long id;
    private Long clientId;
    private BigDecimal balance;
}
