package com.example.ticketing.repository;

import com.example.ticketing.dto.RequestVenueDTO;
import com.example.ticketing.dto.ResponseVenueDTO;
import com.example.ticketing.model.Venue;

import java.util.List;

public interface IVenueRepository {
    List<ResponseVenueDTO> findAll();
    ResponseVenueDTO createVenue(Venue newVenue);
    ResponseVenueDTO updateVenue(Long id,Venue venue);
    ResponseVenueDTO deleteVenue(Long id);
}
