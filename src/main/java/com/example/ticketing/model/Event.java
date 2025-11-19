package com.example.ticketing.model;

import lombok.Setter;

import java.time.LocalDateTime;

public class Event {
    @Setter
    private Long id;
    private String eventName;
    private LocalDateTime eventDate;
    private Long venueId;

}
