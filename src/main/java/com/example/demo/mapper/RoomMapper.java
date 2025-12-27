package com.example.demo.mapper;


import com.example.demo.dto.request.RoomRequestDto;
import com.example.demo.dto.respone.RoomResponseDto;
import com.example.demo.entity.Room;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface RoomMapper {

    Room toEntity(RoomRequestDto dto);

    RoomResponseDto toDto(Room entity);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void update(RoomRequestDto dto, @MappingTarget Room entity);
}
