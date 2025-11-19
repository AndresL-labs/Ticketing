package com.example.ticketing.service.impl;

import com.example.ticketing.dto.RequestVenueDTO;
import com.example.ticketing.mapper.VenueMapper;
import com.example.ticketing.model.Venue;
import com.example.ticketing.service.IVenueService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class VenueServiceImpl implements IVenueService {
    private final List<Venue> venueList = new ArrayList<>();
    private final AtomicLong idGen = new AtomicLong(1);

    @Override
    public List<RequestVenueDTO> findAll() {
        return VenueMapper.INSTANCE.toDTOList(venueList);
    }

    @Override
    public RequestVenueDTO createVenue(RequestVenueDTO venueDTO) {
        Venue venue = VenueMapper.INSTANCE.toEntity(venueDTO);
        venue.setId(idGen.getAndIncrement());
        venueList.add(venue);
        return VenueMapper.INSTANCE.toDTO(venue);
    }
}
