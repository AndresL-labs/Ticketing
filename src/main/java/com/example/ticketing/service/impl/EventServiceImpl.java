package com.example.ticketing.service.impl;

import com.example.ticketing.dto.RequestEventDTO;
import com.example.ticketing.dto.ResponseEventDTO;
import com.example.ticketing.mapper.EventMapper;
import com.example.ticketing.model.Event;
import com.example.ticketing.repository.IEventRepository;
import com.example.ticketing.service.IEventService;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Profile("dev")
public class EventServiceImpl implements IEventService {

    private final IEventRepository eventRepository;

    public EventServiceImpl(IEventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    @Override
    public List<ResponseEventDTO> findAll() {
        return eventRepository.findAll();
    }

    @Override
    public ResponseEventDTO save(RequestEventDTO dto) {
        Event event = EventMapper.INSTANCE.toEntity(dto);
        return eventRepository.save(event);
    }

    @Override
    public ResponseEventDTO update(Long id, RequestEventDTO event) {
        Event eventToUpdate = EventMapper.INSTANCE.toEntity(event);
        return eventRepository.update(id, eventToUpdate);
    }

    @Override
    public ResponseEventDTO delete(Long id) {
        return eventRepository.delete(id);
    }
}
