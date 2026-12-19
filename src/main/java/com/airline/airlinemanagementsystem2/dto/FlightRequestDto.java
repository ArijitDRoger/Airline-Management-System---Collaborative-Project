package com.airline.airlinemanagementsystem2.dto;

import com.airline.airlinemanagementsystem2.entity.Aircraft;
import com.airline.airlinemanagementsystem2.entity.Airport;
import com.airline.airlinemanagementsystem2.entity.Flight;
import com.airline.airlinemanagementsystem2.entity.FlightStatus;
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
    private FlightStatus flightStatus;

    private Aircraft aircraft;
    private Airport airport;
//    private String originCode;
//    private String destinationCode;

    private int version;
}
