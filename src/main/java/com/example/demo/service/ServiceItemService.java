package com.example.demo.service;



import com.example.demo.dto.request.ServiceItemRequestDto;
import com.example.demo.dto.respone.ServiceItemResponseDto;

import java.util.List;

public interface ServiceItemService {
    List<ServiceItemResponseDto> getActive();
    ServiceItemResponseDto getById(Long id);
    ServiceItemResponseDto create(ServiceItemRequestDto dto);
    ServiceItemResponseDto update(Long id, ServiceItemRequestDto dto);
    void delete(Long id);
}
