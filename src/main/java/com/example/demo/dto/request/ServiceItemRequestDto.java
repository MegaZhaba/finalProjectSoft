package com.example.demo.dto.request;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter @Setter
public class ServiceItemRequestDto {
    private String name;
    private BigDecimal price;
    private boolean active;
}
