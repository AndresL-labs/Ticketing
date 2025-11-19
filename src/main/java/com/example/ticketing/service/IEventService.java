package com.example.ticketing.service;

import com.example.ticketing.dto.EventDTO;

import java.util.List;

public interface IEventService {
    List<EventDTO> findAll();
    EventDTO save(EventDTO eventDTO);
}
