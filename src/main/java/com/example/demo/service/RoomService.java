package com.example.demo.service;


import com.example.demo.dto.request.RoomRequestDto;
import com.example.demo.dto.respone.RoomResponseDto;

import java.util.List;

public interface RoomService {
    List<RoomResponseDto> getActiveRooms();
    RoomResponseDto getById(Long id);

    RoomResponseDto create(RoomRequestDto dto);
    RoomResponseDto update(Long id, RoomRequestDto dto);
    void delete(Long id);
}
