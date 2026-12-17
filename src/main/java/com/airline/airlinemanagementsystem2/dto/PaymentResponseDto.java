package com.airline.airlinemanagementsystem2.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
public class PaymentResponseDto {
    private Long id;
    private BigDecimal amount;
    private String status;
    private LocalDateTime paidAt;
}
