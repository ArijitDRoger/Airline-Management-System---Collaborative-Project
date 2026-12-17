package com.airline.airlinemanagementsystem2.controller;

import com.airline.airlinemanagementsystem2.dto.BookingRequestDto;
import com.airline.airlinemanagementsystem2.dto.BookingResponseDto;
import com.airline.airlinemanagementsystem2.entity.Booking;
import com.airline.airlinemanagementsystem2.service.BookingService;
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
@RequestMapping("/bookings")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    // create booking
    @PostMapping("/create/user/{userId}")
    public ResponseEntity<Map<String,Object>> create(@RequestBody BookingRequestDto bookingRequestDto, @PathVariable long userId) {
        try {
            BookingResponseDto bookingResponseDto = bookingService.createBooking(bookingRequestDto, userId);

            Map<String,Object> response = new HashMap<>();
            response.put("message","created!");
            response.put("booking",bookingResponseDto);

            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    // get booking by id
    @GetMapping("/user/{id}")
    public List<Booking> byUser(@PathVariable long id) {
        return bookingService.getBookingsByUser(id);
    }

    @PatchMapping("/{bookingId}/user/{userId}")
    public ResponseEntity<Map<String,Object>> update(@PathVariable long bookingId, @PathVariable long userId, @RequestBody BookingRequestDto bookingRequestDto){
        BookingResponseDto bookingResponseDto = bookingService.updateBooking(bookingId,userId,bookingRequestDto);

        Map<String,Object> response = new HashMap<>();
        response.put("message","updated!");
        response.put("Booking",bookingResponseDto);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    // cancel booking by user id
    @PatchMapping("/cancel/booking/{bookingId}/user/{userId}")
    public ResponseEntity<Map<String,String>> cancel(@PathVariable long bookingId, @PathVariable long userId) {
        if(bookingService.cancelBooking(bookingId, userId) == null){
            Map<String,String> response = new HashMap<>();
            response.put("message","No Booking Found!");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
        Map<String,String> response = new HashMap<>();
        response.put("message","Booking Cancelled!");
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

}