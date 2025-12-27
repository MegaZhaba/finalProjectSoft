package com.example.demo.dto.request;

import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.Set;

@Getter @Setter
public class BookingRequestDto {
    private Long roomId;
    private Instant startTime;
    private Instant endTime;
    private Set<Long> serviceItemIds; // какие услуги добавляем
}
