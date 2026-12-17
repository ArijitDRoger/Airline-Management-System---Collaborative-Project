package com.airline.airlinemanagementsystem2.dto;

import com.airline.airlinemanagementsystem2.entity.Seat;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class AircraftResponseDto {
    private long aircraftId;
    private String registrationNo;
    private String model;
    private List<Seat> seats = new ArrayList<>();
}
