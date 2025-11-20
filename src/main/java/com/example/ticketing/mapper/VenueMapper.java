package com.example.ticketing.mapper;

import com.example.ticketing.dto.RequestVenueDTO;
import com.example.ticketing.dto.ResponseVenueDTO;
import com.example.ticketing.model.Venue;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface VenueMapper {

    VenueMapper INSTANCE = Mappers.getMapper(VenueMapper.class);

    Venue toEntity(RequestVenueDTO venueDTO);
    ResponseVenueDTO toDTO(Venue venue);
    List<ResponseVenueDTO> toDTOList(List<Venue> venues);
}
