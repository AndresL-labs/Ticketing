package com.example.ticketing.mapper;

import com.example.ticketing.dto.EventDTO;
import com.example.ticketing.model.Event;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface EventMapper {

    EventMapper INSTANCE = Mappers.getMapper(EventMapper.class);

    Event toEntity(EventDTO eventDTO);
    EventDTO toDTO(Event event);
    List<EventDTO> toDTOList(List<Event> events);
}
