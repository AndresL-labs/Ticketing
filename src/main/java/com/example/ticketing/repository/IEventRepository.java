package com.example.ticketing.repository;

import com.example.ticketing.dto.ResponseEventDTO;
import com.example.ticketing.model.Event;

import java.util.List;

public interface IEventRepository {
    List<ResponseEventDTO> findAll();
    ResponseEventDTO save(Event newEvent);
    ResponseEventDTO update(Long id, Event event);
    ResponseEventDTO delete(Long id);
}
