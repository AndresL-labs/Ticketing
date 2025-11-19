package com.example.ticketing.controller;
import com.example.ticketing.dto.RequestVenueDTO;
import com.example.ticketing.service.IVenueService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/venues")
public class VenueController {

    private final IVenueService venueService;

    public VenueController(IVenueService venueService) {
        this.venueService = venueService;
    }

    @PostMapping
    public ResponseEntity<RequestVenueDTO> createVenue(@RequestBody RequestVenueDTO venueDTO) {
        RequestVenueDTO venueCreated = venueService.createVenue(venueDTO);
        return ResponseEntity.ok(venueCreated);
    }

    @GetMapping
    public ResponseEntity<List<RequestVenueDTO>> getAllVenue() {
        return ResponseEntity.ok(venueService.findAll());
    }
}
