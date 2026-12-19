package com.airline.airlinemanagementsystem2.service;

import com.airline.airlinemanagementsystem2.controller.PaymentController;
import com.airline.airlinemanagementsystem2.dto.BookingRequestDto;
import com.airline.airlinemanagementsystem2.dto.BookingResponseDto;
import com.airline.airlinemanagementsystem2.dto.TicketDto;
import com.airline.airlinemanagementsystem2.entity.*;
import com.airline.airlinemanagementsystem2.repository.BookingRepository;
import com.airline.airlinemanagementsystem2.repository.FlightRepository;
import com.airline.airlinemanagementsystem2.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private FlightRepository flightRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TicketService ticketService;

    @Autowired
    private PaymentService paymentService;

    private BookingResponseDto mapToResponse(Booking booking) {
        BookingResponseDto bookingResponseDto = new BookingResponseDto();
        bookingResponseDto.setPnr(booking.getPnr());
        bookingResponseDto.setBookedAt(booking.getBookedAt());
        bookingResponseDto.setTotalAmount(booking.getTotalAmount());
        bookingResponseDto.setStatus(booking.getStatus());
        bookingResponseDto.setUser(booking.getUser());
        bookingResponseDto.setTickets(booking.getTickets());
        bookingResponseDto.setPayment(booking.getPayment());

        return bookingResponseDto;
    }

    // create booking
    public BookingResponseDto createBooking(BookingRequestDto bookingRequestDto, long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found: " + userId));

        Flight flight = flightRepository.findById(bookingRequestDto.getFlightId())
                .orElseThrow(() -> new RuntimeException("Flight not found: " + bookingRequestDto.getFlightId()));

        Booking booking = new Booking();
        booking.setUser(user);
        booking.setFlight(flight);                       // set BEFORE the first save
        booking.setPnr(bookingRequestDto.getPnr());
        booking.setTotalAmount(bookingRequestDto.getTotalAmount());
        booking.setStatus("BOOKED");
        booking.setBookedAt(LocalDateTime.now());

        booking = bookingRepository.save(booking);

        // payment generation
        Payment payment = paymentService.createPaymentFromBooking(booking, bookingRequestDto.getUpiId());
        booking.setPayment(payment);

        // ticket generation
        Ticket ticket = ticketService.createTicketFromBooking(
                userId, booking.getId(),
                bookingRequestDto.getPassengerId(), bookingRequestDto.getSeatId());
        booking.setTickets(new ArrayList<>(List.of(ticket)));

        return mapToResponse(bookingRepository.save(booking));
    }

    // get booking by user
    public List<Booking> getBookingsByUser(long id) {
        Optional<User> user = userRepository.findById(id);
        if(user == null){
            return null;
        }

        long userId = user.get().getId();


        List<Booking> bookings = bookingRepository.findByUserId(userId);

        return bookings;
    }

    // update booking
    public BookingResponseDto updateBooking(long bookingId, long userId, BookingRequestDto bookingRequestDto){
        Booking booking = bookingRepository.findByUserIdAndId(userId,bookingId);

        booking.setTotalAmount(bookingRequestDto.getTotalAmount());
        booking.setStatus(bookingRequestDto.getStatus());

        return mapToResponse(bookingRepository.save(booking));
    }

    // cancel booking
    public BookingResponseDto cancelBooking(long id, long userId) {
        List<Booking> bookings = bookingRepository.findByUserId(id);

        for (Booking booking : bookings){
            if(userId == booking.getId()){
                booking.setStatus("CANCELLED");
                return mapToResponse(bookingRepository.save(booking));
            }
        }
        return null;
    }
}