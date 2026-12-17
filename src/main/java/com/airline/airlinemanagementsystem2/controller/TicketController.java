package com.airline.airlinemanagementsystem2.controller;

import com.airline.airlinemanagementsystem2.dto.TicketDto;
import com.airline.airlinemanagementsystem2.service.TicketService;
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
@RequestMapping("/tickets")
public class TicketController {

    @Autowired
    TicketService ticketService;

    // create ticket
    @PostMapping("/user/{userId}/booking/{bookingId}")
    public ResponseEntity<Map<String,Object>> create(@RequestBody TicketDto ticketDto, @PathVariable long userId, @PathVariable long bookingId){
        TicketDto td = ticketService.createTicket(ticketDto, userId, bookingId);

        Map<String, Object> response = new HashMap<>();
        response.put("message","Ticket Generated!");
        response.put("ticket details",td);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // get ticket
    @GetMapping("/user/{userId}/booking/{bookingId}")
    public TicketDto viewTicket(@PathVariable long userId, @PathVariable long bookingId){
        TicketDto ticketDto = ticketService.viewTicket(userId, bookingId);

        return ticketDto;
    }

    @PutMapping("/user/{userId}/booking/{bookingId}")
    public ResponseEntity<Map<String,Object>> updateTicket(@RequestBody TicketDto ticketDto, @PathVariable long userId, @PathVariable long bookingId){
        TicketDto ticketDto1 = ticketService.updateTicket(ticketDto,userId,bookingId);

        Map<String,Object> response = new HashMap<>();
        response.put("message","ticket updated!");
        response.put("ticket",ticketDto);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PatchMapping("/user/{userId}/booking/{bookingId}")
    public String deleteTicket(long userId, long bookingId){
        return ticketService.deleteTicket(userId,bookingId);
    }
}
