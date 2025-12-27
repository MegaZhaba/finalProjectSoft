package com.example.demo.controller;

import com.example.demo.dto.request.ServiceItemRequestDto;
import com.example.demo.dto.respone.ServiceItemResponseDto;
import com.example.demo.service.ServiceItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/services")
@RequiredArgsConstructor
public class ServiceItemController {

    private final ServiceItemService service;

    @GetMapping("/active")
    public List<ServiceItemResponseDto> active() {
        return service.getActive();
    }

    @GetMapping("/{id}")
    public ServiceItemResponseDto get(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<ServiceItemResponseDto> create(@RequestBody ServiceItemRequestDto dto) {
        return ResponseEntity.status(201).body(service.create(dto));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ServiceItemResponseDto update(@PathVariable Long id, @RequestBody ServiceItemRequestDto dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
