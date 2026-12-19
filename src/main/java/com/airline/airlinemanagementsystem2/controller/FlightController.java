package com.airline.airlinemanagementsystem2.controller;

import com.airline.airlinemanagementsystem2.dto.FlightRequestDto;
import com.airline.airlinemanagementsystem2.dto.FlightResponseDto;
import com.airline.airlinemanagementsystem2.dto.UserRequestDto;
import com.airline.airlinemanagementsystem2.dto.UserResponseDto;
import com.airline.airlinemanagementsystem2.service.FlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin(
        origins = {"http://localhost:5173", "http://127.0.0.1:5173"},
        methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT,
                RequestMethod.PATCH, RequestMethod.DELETE, RequestMethod.OPTIONS}
)
@RequestMapping("/flights")
public class FlightController {

    @Autowired
    FlightService flightService;

    // Create Flight
    @PostMapping("/create/{aircraftId}")
    public ResponseEntity<Map<String,Object>> createUser(@RequestBody FlightRequestDto flightRequestDto,@PathVariable long aircraftId){
        FlightResponseDto createdFlight = flightService.createFlight(flightRequestDto,aircraftId);

        if(createdFlight == null){
            Map<String,Object> response = new HashMap<>();
            response.put("message","Not Accept Null Value!");
            response.put("Flight",flightRequestDto);

            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        }

        Map<String,Object> response = new HashMap<>();
        response.put("message","Flight Added!");
        response.put("Flight",createdFlight);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Get All Flights
    @GetMapping("/getAll")
    public List<FlightResponseDto> getAllFlights() {
        return flightService.getAllFlights();
    }

    // Get Flight By Id

    // Update Flight By Id

    // Delete Flight By Id

}
