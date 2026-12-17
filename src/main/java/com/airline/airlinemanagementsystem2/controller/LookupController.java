package com.airline.airlinemanagementsystem2.controller;

import com.airline.airlinemanagementsystem2.repository.AircraftRepository;
import com.airline.airlinemanagementsystem2.repository.AirportRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@CrossOrigin(origins = {"http://localhost:5173", "http://127.0.0.1:5173"})
@RequestMapping("/lookup")
public class LookupController {

    record AircraftOption(Long id, String registrationNo, String model) {}
    record AirportOption(String airportCode, String name, String city) {}

    @Autowired
    private AircraftRepository aircraftRepository;
    @Autowired
    private AirportRepository airportRepository;

    @GetMapping("/aircraft")
    public List<AircraftOption> aircraft() {
        return aircraftRepository.findAll().stream()
                .map(a -> new AircraftOption(a.getId(), a.getRegistrationNo(), a.getModel()))
                .toList();
    }

    @GetMapping("/airports")
    public List<AirportOption> airports() {
        return airportRepository.findAll().stream()
                .map(a -> new AirportOption(
                        a.getAirportCode(), a.getName(),
                        a.getLocation() != null ? a.getLocation().getCity() : ""))
                .toList();
    }
}
