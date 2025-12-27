package com.example.demo.controller;

import com.example.demo.dto.request.RoomRequestDto;
import com.example.demo.dto.respone.RoomResponseDto;
import com.example.demo.service.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rooms")
@RequiredArgsConstructor
public class RoomController {

    private final RoomService roomService;

    // публично: активные комнаты
    @GetMapping("/active")
    public List<RoomResponseDto> active() {
        return roomService.getActiveRooms();
    }

    @GetMapping("/{id}")
    public RoomResponseDto get(@PathVariable Long id) {
        return roomService.getById(id);
    }

    // admin CRUD
    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<RoomResponseDto> create(@RequestBody RoomRequestDto dto) {
        return ResponseEntity.status(201).body(roomService.create(dto));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public RoomResponseDto update(@PathVariable Long id, @RequestBody RoomRequestDto dto) {
        return roomService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        roomService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
