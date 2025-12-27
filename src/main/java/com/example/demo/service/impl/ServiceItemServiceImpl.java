package com.example.demo.service.impl;


import com.example.demo.dto.request.ServiceItemRequestDto;
import com.example.demo.dto.respone.ServiceItemResponseDto;
import com.example.demo.entity.ServiceItem;
import com.example.demo.mapper.ServiceItemMapper;
import com.example.demo.repository.ServiceItemRepository;
import com.example.demo.service.ServiceItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ServiceItemServiceImpl implements ServiceItemService {

    private final ServiceItemRepository repo;
    private final ServiceItemMapper mapper;

    @Override
    public List<ServiceItemResponseDto> getActive() {
        return repo.findAllByActiveTrue().stream().map(mapper::toDto).toList();
    }

    @Override
    public ServiceItemResponseDto getById(Long id) {
        ServiceItem item = repo.findById(id).orElseThrow(() -> new RuntimeException("ServiceItem not found"));
        return mapper.toDto(item);
    }

    @Override
    public ServiceItemResponseDto create(ServiceItemRequestDto dto) {
        if (repo.findByName(dto.getName()).isPresent()) throw new RuntimeException("Service name already exists");
        ServiceItem item = mapper.toEntity(dto);
        return mapper.toDto(repo.save(item));
    }

    @Override
    public ServiceItemResponseDto update(Long id, ServiceItemRequestDto dto) {
        ServiceItem item = repo.findById(id).orElseThrow(() -> new RuntimeException("ServiceItem not found"));
        mapper.update(dto, item);
        return mapper.toDto(repo.save(item));
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
