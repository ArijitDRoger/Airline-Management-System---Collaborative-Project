package com.airline.airlinemanagementsystem2.controller;

import com.airline.airlinemanagementsystem2.dto.PassengerRequestDto;
import com.airline.airlinemanagementsystem2.dto.PassengerResponseDto;
import com.airline.airlinemanagementsystem2.service.PassengerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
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
    @PostMapping("/{userId}")
    public ResponseEntity<Map<String, Object>> createPassenger(@RequestBody PassengerRequestDto passengerRequestDto, @PathVariable long userId){

        PassengerResponseDto createdPassenger = passengerService.createPassenger(passengerRequestDto, userId);

        if(createdPassenger == null){
            Map<String,Object> response = new HashMap<>();
            response.put("message", "Not Accept Null Value!");
            response.put("passenger", passengerRequestDto);

            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        }

        Map<String,Object> response = new HashMap<>();
        response.put("message", "Passenger Added!");
        response.put("passenger", createdPassenger);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    //Get Passenger by id
    @GetMapping("/getPassengerById/{userId}/{passengerId}")
    public PassengerResponseDto getPassenger(@PathVariable long userId, @PathVariable long passengerId){

        return passengerService.getPassengerById(userId, passengerId);
    }

    //Get all Passenger
    @GetMapping("/getAll/{userId}")
    public List<PassengerResponseDto> getAllPassengers(@PathVariable long userId){

        return passengerService.getAllPassenger(userId);
    }

    //Update Passenger
    @PatchMapping("/update/{userId}/{passengerId}")
    public ResponseEntity<Map<String, Object>> updateFullName(PassengerRequestDto passengerRequestDto,
                                                              @PathVariable long userId,
                                                              @PathVariable long passengerId){
        PassengerResponseDto updatePassenger = passengerService.updatePassenger(passengerRequestDto,
                userId,
                passengerId);

        if(updatePassenger == null){
            Map<String,Object> response = new HashMap<>();
            response.put("message", "Update Terminated!");
            response.put("passenger", passengerRequestDto);

            return ResponseEntity.status(HttpStatus.OK).body(response);
        }

        Map<String,Object> response = new HashMap<>();
        response.put("message", "Passenger Updated!");
        response.put("passenger", updatePassenger);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    //Delete Passenger(Soft)
    @PatchMapping("/delete-soft/{userId}/{passengerId}")
    public ResponseEntity<String> deletePassengerSoft(@PathVariable long userId,@PathVariable long passengerId){
        String message = passengerService.deletePassengerSoft(userId, passengerId);
        return ResponseEntity.status(HttpStatus.OK).body(message);
    }

    //Delete Passenger(Hard)
    @DeleteMapping("/delete/{userId}/{passengerId}")
    public ResponseEntity<String> deletePassenger(@PathVariable long userId, @PathVariable long passengerId){
        String message = passengerService.deletePassenger(userId, passengerId);
        return ResponseEntity.status(HttpStatus.OK).body(message);
    }
}
