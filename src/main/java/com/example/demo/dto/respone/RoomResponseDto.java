package com.example.demo.dto.respone;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RoomResponseDto {
    private Long id;
    private String name;
    private int capacity;
    private String location;
    private BigDecimal hourlyRate;
    private boolean active;
    private Instant createdAt;
}
