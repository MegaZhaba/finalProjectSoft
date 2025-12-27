package com.example.demo.mapper;


import com.example.demo.dto.respone.PaymentResponseDto;
import com.example.demo.entity.Payment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PaymentMapper {

    @Mapping(source = "booking.id", target = "bookingId")
    PaymentResponseDto toDto(Payment entity);
}
