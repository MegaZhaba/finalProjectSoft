package com.example.demo.mapper;


import com.example.demo.dto.request.ServiceItemRequestDto;
import com.example.demo.dto.respone.ServiceItemResponseDto;
import com.example.demo.entity.ServiceItem;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface ServiceItemMapper {

    ServiceItem toEntity(ServiceItemRequestDto dto);

    ServiceItemResponseDto toDto(ServiceItem entity);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void update(ServiceItemRequestDto dto, @MappingTarget ServiceItem entity);
}
