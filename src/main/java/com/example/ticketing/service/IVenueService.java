package com.example.ticketing.service;

import com.example.ticketing.dto.RequestVenueDTO;

import java.util.List;

public interface IVenueService {
    List<RequestVenueDTO> findAll();
    RequestVenueDTO createVenue(RequestVenueDTO venueDTO);
}
