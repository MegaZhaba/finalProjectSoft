package com.example.demo.service.impl;


import com.example.demo.dto.request.RoomRequestDto;
import com.example.demo.dto.respone.RoomResponseDto;
import com.example.demo.entity.Room;
import com.example.demo.mapper.RoomMapper;
import com.example.demo.repository.RoomRepository;
import com.example.demo.service.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoomServiceImpl implements RoomService {

    private final RoomRepository roomRepository;
    private final RoomMapper roomMapper;

    @Override
    public List<RoomResponseDto> getActiveRooms() {
        return roomRepository.findAllByActiveTrue().stream().map(roomMapper::toDto).toList();
    }

    @Override
    public RoomResponseDto getById(Long id) {
        Room room = roomRepository.findById(id).orElseThrow(() -> new RuntimeException("Room not found"));
        return roomMapper.toDto(room);
    }

    @Override
    public RoomResponseDto create(RoomRequestDto dto) {
        Room room = roomMapper.toEntity(dto);
        return roomMapper.toDto(roomRepository.save(room));
    }

    @Override
    public RoomResponseDto update(Long id, RoomRequestDto dto) {
        Room room = roomRepository.findById(id).orElseThrow(() -> new RuntimeException("Room not found"));
        roomMapper.update(dto, room);
        return roomMapper.toDto(roomRepository.save(room));
    }

    @Override
    public void delete(Long id) {
        if (!roomRepository.existsById(id)) throw new RuntimeException("Room not found");
        roomRepository.deleteById(id);
    }
}
