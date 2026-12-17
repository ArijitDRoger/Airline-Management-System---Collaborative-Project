package com.airline.airlinemanagementsystem2.controller;

import com.airline.airlinemanagementsystem2.dto.PassengerRequestDto;
import com.airline.airlinemanagementsystem2.dto.PassengerResponseDto;
import com.airline.airlinemanagementsystem2.service.PassengerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin(origins = {"http://localhost:5173", "http://127.0.0.1:5173"})
@RequestMapping("/passengers")
public class PassengerController {

    @Autowired
    PassengerService passengerService;

    //Creat Passenger
    @PostMapping("/passengers/{userId}")
    public ResponseEntity<Map<String, Object>> craetePassenger(@RequestBody PassengerRequestDto passengerRequestDto, @PathVariable long userId){

        PassengerResponseDto craetedPassenger = passengerService.createPasseneger(passengerRequestDto, userId);

        if(craetedPassenger == null){
            Map<String,Object> responce = new HashMap<>();
            responce.put("messege", "Not Accept Null Value!");
            responce.put("passenger", passengerRequestDto);

            return ResponseEntity.status(HttpStatus.CREATED).body(responce);
        }

        Map<String,Object> responce = new HashMap<>();
        responce.put("messege", "Passenger Added!");
        responce.put("passenger", craetedPassenger);

        return ResponseEntity.status(HttpStatus.CREATED).body(responce);
    }

    //Get all Passenger
    @GetMapping("/getAll")
    public List<PassengerResponseDto> getAllPassengers(){

        List<PassengerResponseDto> passengers = passengerService.getAllPassenger();

        return passengers;
    }

    //Update Passenger

    //Delete Passenger
}
