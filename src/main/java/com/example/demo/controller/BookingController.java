package com.example.demo.controller;

import com.example.demo.dto.request.BookingRequestDto;
import com.example.demo.dto.respone.BookingResponseDto;
import com.example.demo.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_USER','ROLE_MANAGER','ROLE_ADMIN')")
    public ResponseEntity<BookingResponseDto> create(@RequestBody BookingRequestDto dto) {
        return ResponseEntity.status(201).body(bookingService.createForCurrentUser(dto));
    }

    @GetMapping("/me")
    @PreAuthorize("hasAnyAuthority('ROLE_USER','ROLE_MANAGER','ROLE_ADMIN')")
    public List<BookingResponseDto> my() {
        return bookingService.myBookings();
    }

    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_MANAGER','ROLE_ADMIN')")
    public List<BookingResponseDto> all() {
        return bookingService.allBookings();
    }

    @PostMapping("/{id}/cancel")
    @PreAuthorize("hasAnyAuthority('ROLE_USER','ROLE_MANAGER','ROLE_ADMIN')")
    public BookingResponseDto cancel(@PathVariable Long id) {
        return bookingService.cancelMyBooking(id);
    }
}
