package com.airline.airlinemanagementsystem2.controller;

import com.airline.airlinemanagementsystem2.dto.AircraftRequestDto;
import com.airline.airlinemanagementsystem2.dto.AircraftResponseDto;
import com.airline.airlinemanagementsystem2.dto.FlightRequestDto;
import com.airline.airlinemanagementsystem2.dto.FlightResponseDto;
import com.airline.airlinemanagementsystem2.service.AircraftService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@CrossOrigin(
        origins = {"http://localhost:5173", "http://127.0.0.1:5173"},
        methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT,
                RequestMethod.PATCH, RequestMethod.DELETE, RequestMethod.OPTIONS}
)
@RequestMapping("/aircraft")
public class AircraftController {

    @Autowired
    AircraftService aircraftService;

    // Create Aircraft
    @PostMapping("/create")
    public ResponseEntity<Map<String,Object>> createUser(@RequestBody AircraftRequestDto aircraftRequestDto){
        AircraftResponseDto createdAircraft = aircraftService.createAircraft(aircraftRequestDto);

        if(createdAircraft == null){
            Map<String,Object> response = new HashMap<>();
            response.put("message","Not Accept Null Value!");
            response.put("Aircraft",aircraftRequestDto);

            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        }

        Map<String,Object> response = new HashMap<>();
        response.put("message","Flight Added!");
        response.put("Flight",createdAircraft);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
