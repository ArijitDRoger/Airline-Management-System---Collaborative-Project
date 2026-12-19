package com.airline.airlinemanagementsystem2.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Flight {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long flightId;

    private String flightNo;
    private String departureTime;
    private String arrivalTime;
    private double baseFare;
    @Enumerated(EnumType.STRING)
    private FlightStatus flightStatus;
    private int version;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "aircraft_id")
    private Aircraft aircraft;

    @ManyToOne
    @JoinColumn(name = "airport_airport_code")
    private Airport airport;

//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "origin_code")
//    private Airport origin;
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "destination_code")
//    private Airport destination;

}
