package com.example.demo.service;



import com.example.demo.dto.request.BookingRequestDto;
import com.example.demo.dto.respone.BookingResponseDto;

import java.util.List;

public interface BookingService {
    BookingResponseDto createForCurrentUser(BookingRequestDto dto);
    List<BookingResponseDto> myBookings();
    List<BookingResponseDto> allBookings(); // manager/admin
    BookingResponseDto cancelMyBooking(Long bookingId);
}
