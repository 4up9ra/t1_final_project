package com.example.t1_final_project.controller;

import com.example.t1_final_project.dto.LimitDto;
import com.example.t1_final_project.dto.PaymentRequestDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@RequestMapping("/api/v1/limits")
public interface LimitController {

    @Operation(
            summary = "Получить список всех лимитов",
            description = "Возвращает список всех лимитов"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Список лимитов успешно получен"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Лимиты не найдены",
                    content = @Content(
                            schema = @Schema(implementation = String.class)
                    )
            )
    })
    @GetMapping
    ResponseEntity<List<LimitDto>> findAll();

    @Operation(
            summary = "Провести платеж для клиента",
            description = "Проводит платеж для указанного клиента"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Платеж успешно проведен"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Некорректный запрос",
                    content = @Content(
                            schema = @Schema(implementation = String.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "402",
                    description = "Недостаточно средств",
                    content = @Content(
                            schema = @Schema(implementation = String.class)
                    )
            )
    })
    @PostMapping("pay")
    ResponseEntity<LimitDto> pay(@Valid @RequestBody PaymentRequestDto paymentRequestDto);
}
