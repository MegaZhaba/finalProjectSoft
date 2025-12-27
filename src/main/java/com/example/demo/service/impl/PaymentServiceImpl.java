package com.example.demo.service.impl;

import com.example.demo.dto.request.PaymentRequestDto;
import com.example.demo.dto.respone.PaymentResponseDto;
import com.example.demo.entity.Booking;
import com.example.demo.entity.Payment;
import com.example.demo.mapper.PaymentMapper;
import com.example.demo.repository.BookingRepository;
import com.example.demo.repository.PaymentRepository;
import com.example.demo.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final BookingRepository bookingRepository;
    private final PaymentMapper paymentMapper;

    @Override
    public PaymentResponseDto createOrUpdate(PaymentRequestDto dto) {
        Booking booking = bookingRepository.findById(dto.getBookingId())
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        Payment payment = paymentRepository.findByBooking_Id(dto.getBookingId())
                .orElse(Payment.builder().booking(booking).build());

        payment.setAmount(dto.getAmount());
        payment.setStatus(dto.getStatus());

        Payment saved = paymentRepository.save(payment);
        return paymentMapper.toDto(saved);
    }

    @Override
    public PaymentResponseDto getByBooking(Long bookingId) {
        Payment p = paymentRepository.findByBooking_Id(bookingId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
        return paymentMapper.toDto(p);
    }
}
