package com.airline.airlinemanagementsystem2.dto;

import com.airline.airlinemanagementsystem2.entity.Flight;
import com.airline.airlinemanagementsystem2.entity.Payment;
import com.airline.airlinemanagementsystem2.entity.Ticket;
import com.airline.airlinemanagementsystem2.entity.User;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class BookingRequestDto {
    private long id;
    private String pnr;
    private LocalDateTime bookedAt;
    private BigDecimal totalAmount;
    private String status;
    private Flight flight;
    private User user;
    private List<Ticket> tickets = new ArrayList<>();
    private Payment payment;
    private Long flightId;
    private Long passengerId;
    private Long seatId;
    private String upiId;
}