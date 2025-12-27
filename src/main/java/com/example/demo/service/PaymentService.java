package com.example.demo.service;

import com.example.demo.dto.request.PaymentRequestDto;
import com.example.demo.dto.respone.PaymentResponseDto;

public interface PaymentService {
    PaymentResponseDto createOrUpdate(PaymentRequestDto dto); // manager/admin
    PaymentResponseDto getByBooking(Long bookingId);          // user owner / manager/admin
}
