package com.airline.airlinemanagementsystem2.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FlightRequestDto {
    private long flightId;

    private String flightNo;
    private String departureTime;
    private String arrivalTime;
    private double baseFare;
    private String status;

    private Long aircraftId;
    private String originCode;
    private String destinationCode;

    private int version;
}
