package com.example.demo.mapper;


import com.example.demo.dto.respone.BookingResponseDto;
import com.example.demo.entity.Booking;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = {ServiceItemMapper.class})
public interface BookingMapper {
    BookingResponseDto toDto(Booking entity);
}
