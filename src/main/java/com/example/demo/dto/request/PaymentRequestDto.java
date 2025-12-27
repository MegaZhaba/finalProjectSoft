package com.example.demo.dto.request;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter @Setter
public class PaymentRequestDto {
    private Long bookingId;
    private BigDecimal amount;
    private String status; // например CREATED/PAID/CANCELED
}
