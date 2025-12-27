package com.example.demo.dto.request;

import lombok.*;

import java.math.BigDecimal;

@Getter @Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RoomRequestDto {
    private String name;
    private int capacity;
    private String location;
    private BigDecimal hourlyRate;
    private boolean active;
}
