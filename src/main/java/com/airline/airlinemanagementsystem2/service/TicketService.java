package com.airline.airlinemanagementsystem2.service;

import com.airline.airlinemanagementsystem2.dto.TicketDto;
import com.airline.airlinemanagementsystem2.dto.UserRequestDto;
import com.airline.airlinemanagementsystem2.entity.Booking;
import com.airline.airlinemanagementsystem2.entity.Seat;
import com.airline.airlinemanagementsystem2.entity.Ticket;
import com.airline.airlinemanagementsystem2.entity.User;
import com.airline.airlinemanagementsystem2.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.awt.print.Book;
import java.util.Optional;

@Service
public class TicketService {

    @Autowired
    TicketRepository ticketRepository;
    @Autowired
    BookingRepository bookingRepository;
    @Autowired
    UserRepository userRepository;
    @Autowired
    PassengerRepository passengerRepository;
    @Autowired
    SeatRepository seatRepository;

    ModelMapper modelMapper = new ModelMapper();

    // create ticket
    public TicketDto createTicket(TicketDto ticketDto, long userId, long bookingId){

        Optional<User> user = userRepository.findById(userId);

        Booking booking = bookingRepository.findByUserIdAndId(userId,bookingId);

        Ticket ticket = new Ticket();
        ticket.setFare(booking.getTotalAmount());
        ticket.setStatus("CONFIRMED");
        ticket.setBooking(booking);
        ticket.setFlight(booking.getFlight());
//        ticket.setAddons();

        ticketRepository.save(ticket);

        return modelMapper.map(ticket, TicketDto.class);
    }


    public Ticket createTicketFromBooking(long userId, long bookingId, long passengerId, long seatId){

        Booking booking = bookingRepository.findByUserIdAndId(userId, bookingId);

        Ticket ticket = new Ticket();
        ticket.setFare(booking.getTotalAmount());
        ticket.setStatus("CONFIRMED");
        ticket.setBooking(booking);
        ticket.setFlight(booking.getFlight());
        ticket.setPassenger(passengerRepository.findById(passengerId).orElseThrow());
        ticket.setSeat(seatRepository.findById(seatId).orElseThrow());

        ticketRepository.save(ticket);
        return ticket;
    }

    // get ticket
    public TicketDto viewTicket(long userId, long bookingId){
        Optional<User> user = userRepository.findById(userId);
        Booking booking = bookingRepository.findByUserIdAndId(user.get().getId(),bookingId);

        Ticket ticket = ticketRepository.findTicketByBookingId(booking.getId());

        return modelMapper.map(ticket,TicketDto.class);
    }

    // update ticket
    public TicketDto updateTicket(TicketDto ticketDto, long userId, long bookingId){

        Optional<User> user = userRepository.findById(userId);

        Booking booking = bookingRepository.findByUserIdAndId(userId,bookingId);

        Ticket ticket = new Ticket();
        ticket.setFare(booking.getTotalAmount());
        ticket.setStatus(ticketDto.getStatus());
        ticket.setBooking(booking);
        ticket.setFlight(booking.getFlight());


        ticketRepository.save(ticket);

        return modelMapper.map(ticket, TicketDto.class);
    }

    // cancel ticket
    public String deleteTicket(long userId, long bookingId){
        Optional<User> user = userRepository.findById(userId);

        Booking booking = bookingRepository.findByUserIdAndId(userId,bookingId);

        Ticket ticket = ticketRepository.findTicketByBookingId(booking.getId());

        ticket.setStatus("CANCELLED");

        return "Ticket Cancelled!!";
    }
}
