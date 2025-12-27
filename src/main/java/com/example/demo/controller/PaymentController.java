package com.example.demo.controller;

import com.example.demo.dto.request.PaymentRequestDto;
import com.example.demo.dto.respone.PaymentResponseDto;
import com.example.demo.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    // создать/обновить оплату — manager/admin
    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_MANAGER','ROLE_ADMIN')")
    public ResponseEntity<PaymentResponseDto> createOrUpdate(@RequestBody PaymentRequestDto dto) {
        return ResponseEntity.status(201).body(paymentService.createOrUpdate(dto));
    }

    // посмотреть оплату по брони — все авторизованные (в идеале проверить владельца в сервисе)
    @GetMapping("/booking/{bookingId}")
    @PreAuthorize("isAuthenticated()")
    public PaymentResponseDto get(@PathVariable Long bookingId) {
        return paymentService.getByBooking(bookingId);
    }
}
