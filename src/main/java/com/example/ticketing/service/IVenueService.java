package com.example.ticketing.service;

import com.example.ticketing.dto.RequestVenueDTO;
import com.example.ticketing.dto.ResponseVenueDTO;

import java.util.List;

public interface IVenueService {
    List<ResponseVenueDTO> findAll();
    ResponseVenueDTO createVenue(RequestVenueDTO venueDTO);
    ResponseVenueDTO updateVenue(Long id, RequestVenueDTO venueDTO);
    ResponseVenueDTO deleteVenue(Long id);
}
