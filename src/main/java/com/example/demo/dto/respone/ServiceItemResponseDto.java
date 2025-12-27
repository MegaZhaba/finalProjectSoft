package com.example.demo.dto.respone;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
@AllArgsConstructor
public class ServiceItemResponseDto {
    private Long id;
    private String name;
    private BigDecimal price;
    private boolean active;
}
