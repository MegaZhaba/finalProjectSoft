package com.example.demo.service.impl;

import com.example.demo.dto.request.BookingRequestDto;
import com.example.demo.dto.respone.BookingResponseDto;
import com.example.demo.entity.Booking;
import com.example.demo.entity.Room;
import com.example.demo.entity.ServiceItem;
import com.example.demo.entity.User;
import com.example.demo.mapper.BookingMapper;
import com.example.demo.repository.BookingRepository;
import com.example.demo.repository.RoomRepository;
import com.example.demo.repository.ServiceItemRepository;
import com.example.demo.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final RoomRepository roomRepository;
    private final ServiceItemRepository serviceItemRepository;
    private final BookingMapper bookingMapper;

    private User currentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || auth instanceof AnonymousAuthenticationToken) return null;
        return (User) auth.getPrincipal();
    }

    @Override
    public BookingResponseDto createForCurrentUser(BookingRequestDto dto) {
        User user = currentUser();
        if (user == null) throw new RuntimeException("Unauthorized");

        if (dto.getStartTime() == null || dto.getEndTime() == null || !dto.getEndTime().isAfter(dto.getStartTime())) {
            throw new RuntimeException("Invalid time range");
        }

        Room room = roomRepository.findById(dto.getRoomId()).orElseThrow(() -> new RuntimeException("Room not found"));
        if (!room.isActive()) throw new RuntimeException("Room is inactive");

        boolean overlap = bookingRepository.existsByRoom_IdAndEndTimeAfterAndStartTimeBefore(
                room.getId(), dto.getStartTime(), dto.getEndTime()
        );
        if (overlap) throw new RuntimeException("Room is already booked for this time");

        Set<ServiceItem> services = new HashSet<>();
        if (dto.getServiceItemIds() != null && !dto.getServiceItemIds().isEmpty()) {
            for (Long sid : dto.getServiceItemIds()) {
                ServiceItem si = serviceItemRepository.findById(sid)
                        .orElseThrow(() -> new RuntimeException("ServiceItem not found: " + sid));
                if (!si.isActive()) throw new RuntimeException("Service inactive: " + si.getName());
                services.add(si);
            }
        }

        Booking booking = Booking.builder()
                .user(user)
                .room(room)
                .startTime(dto.getStartTime())
                .endTime(dto.getEndTime())
                .status("CREATED")
                .services(services)
                .build();

        return bookingMapper.toDto(bookingRepository.save(booking));
    }

    @Override
    public List<BookingResponseDto> myBookings() {
        User user = currentUser();
        if (user == null) throw new RuntimeException("Unauthorized");
        return bookingRepository.findAllByUser(user).stream().map(bookingMapper::toDto).toList();
    }

    @Override
    public List<BookingResponseDto> allBookings() {
        return bookingRepository.findAll().stream().map(bookingMapper::toDto).toList();
    }

    @Override
    public BookingResponseDto cancelMyBooking(Long bookingId) {
        User user = currentUser();
        if (user == null) throw new RuntimeException("Unauthorized");

        Booking b = bookingRepository.findById(bookingId).orElseThrow(() -> new RuntimeException("Booking not found"));
        if (!b.getUser().getId().equals(user.getId())) throw new RuntimeException("Forbidden");

        b.setStatus("CANCELED");
        return bookingMapper.toDto(bookingRepository.save(b));
    }
}
