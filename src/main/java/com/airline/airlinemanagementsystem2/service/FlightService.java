package com.airline.airlinemanagementsystem2.service;

import com.airline.airlinemanagementsystem2.dto.FlightRequestDto;
import com.airline.airlinemanagementsystem2.dto.FlightResponseDto;
import com.airline.airlinemanagementsystem2.entity.Flight;
import com.airline.airlinemanagementsystem2.repository.AircraftRepository;
import com.airline.airlinemanagementsystem2.repository.AirportRepository;
import com.airline.airlinemanagementsystem2.repository.FlightRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FlightService {

    @Autowired
    FlightRepository flightRepository;

    @Autowired
    private AircraftRepository aircraftRepository;
    @Autowired
    private AirportRepository airportRepository;

    private Flight mapToEntity(FlightRequestDto flightRequestDto){
        if (flightRequestDto.getOriginCode().equals(flightRequestDto.getDestinationCode())) {
            throw new IllegalArgumentException("Origin and destination must be different");
        }
        Flight flight = new Flight();
        flight.setFlightNo(flightRequestDto.getFlightNo());
        flight.setDepartureTime(flightRequestDto.getDepartureTime());
        flight.setArrivalTime(flightRequestDto.getArrivalTime());
        flight.setBaseFare(flightRequestDto.getBaseFare());
        flight.setStatus(flightRequestDto.getStatus());
        flight.setAircraft(aircraftRepository.findById(flightRequestDto.getAircraftId())
                .orElseThrow(() -> new IllegalArgumentException("Aircraft not found")));
        flight.setOrigin(airportRepository.findById(flightRequestDto.getOriginCode())
                .orElseThrow(() -> new IllegalArgumentException("Origin airport not found")));
        flight.setDestination(airportRepository.findById(flightRequestDto.getDestinationCode())
                .orElseThrow(() -> new IllegalArgumentException("Destination airport not found")));

        return flight;
    }

    private FlightResponseDto mapToResponse(Flight flight){
        FlightResponseDto flightResponseDto = new FlightResponseDto();
        flightResponseDto.setFlightNo(flight.getFlightNo());
        flightResponseDto.setDepartureTime(flight.getDepartureTime());
        flightResponseDto.setArrivalTime(flight.getArrivalTime());
        flightResponseDto.setBaseFare(flight.getBaseFare());
        flightResponseDto.setStatus(flight.getStatus());

        return flightResponseDto;
    }

    // create flight
    public FlightResponseDto createFlight(FlightRequestDto flightRequestDto){
        Flight flight = mapToEntity(flightRequestDto);

        flightRepository.save(flight);

        FlightResponseDto flightResponseDto = mapToResponse(flight);

        return flightResponseDto;
    }

    // get all flights
    public List<FlightResponseDto> getAllFlights() {
        return flightRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

}
