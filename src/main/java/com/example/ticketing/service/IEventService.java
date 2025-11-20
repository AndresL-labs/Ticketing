package com.example.ticketing.service;

import com.example.ticketing.dto.RequestEventDTO;
import com.example.ticketing.dto.ResponseEventDTO;
import com.example.ticketing.model.Event;

import java.util.List;

public interface IEventService {
    List<ResponseEventDTO> findAll();
    ResponseEventDTO save(RequestEventDTO eventDTO);
    ResponseEventDTO update(Long id, RequestEventDTO event);
    ResponseEventDTO delete(Long id);
}