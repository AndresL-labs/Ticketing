package com.example.ticketing.mapper;

import com.example.ticketing.dto.RequestEventDTO;
import com.example.ticketing.dto.ResponseEventDTO;
import com.example.ticketing.model.Event;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface EventMapper {

    EventMapper INSTANCE = Mappers.getMapper(EventMapper.class);

    Event toEntity(RequestEventDTO eventDTO);
    ResponseEventDTO toDTO(Event event);
    List<ResponseEventDTO> toDTOList(List<Event> events);
}
