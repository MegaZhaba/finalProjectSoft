package com.example.demo.dto.respone;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;
import java.util.Set;

@Getter
@AllArgsConstructor
public class BookingResponseDto {
    private Long id;
    private Long userId;
    private Long roomId;
    private Instant startTime;
    private Instant endTime;
    private String status;
    private Set<ServiceItemResponseDto> services;
    private Instant createdAt;
}
