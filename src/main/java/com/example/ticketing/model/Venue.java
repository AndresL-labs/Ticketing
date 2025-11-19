package com.example.ticketing.model;

import lombok.Setter;

public class Venue {
    @Setter
    private Long id;
    private String venueName;
    private String location;
    private int capacity;
}
