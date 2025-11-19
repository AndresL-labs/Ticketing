package com.example.ticketing.service.impl;

import com.example.ticketing.dto.EventDTO;
import com.example.ticketing.mapper.EventMapper;
import com.example.ticketing.model.Event;
import com.example.ticketing.service.IEventService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class EventServiceImpl implements IEventService {
    private final List<Event> events = new ArrayList<>();
    private final AtomicLong idGen = new AtomicLong(1);


    @Override
    public List<EventDTO> findAll() {
        return EventMapper.INSTANCE.toDTOList(events);
    }

    @Override
    public EventDTO save(EventDTO dto) {
        Event event = EventMapper.INSTANCE.toEntity(dto);
        event.setId(idGen.getAndIncrement());
        events.add(event);
        return EventMapper.INSTANCE.toDTO(event);
    }
}
