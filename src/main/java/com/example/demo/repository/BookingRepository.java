package com.example.demo.repository;

import com.example.demo.entity.Booking;
import com.example.demo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findAllByUser(User user);

    // простая проверка пересечения броней по комнате
    boolean existsByRoom_IdAndEndTimeAfterAndStartTimeBefore(Long roomId, Instant start, Instant end);
}
