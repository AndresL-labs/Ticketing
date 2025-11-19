package com.example.ticketing.mapper;

import com.example.ticketing.dto.RequestVenueDTO;
import com.example.ticketing.model.Venue;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface VenueMapper {

    VenueMapper INSTANCE = Mappers.getMapper(VenueMapper.class);

    Venue toEntity(RequestVenueDTO venueDTO);
    RequestVenueDTO toDTO(Venue venue);
    List<RequestVenueDTO> toDTOList(List<Venue> venues);
}
