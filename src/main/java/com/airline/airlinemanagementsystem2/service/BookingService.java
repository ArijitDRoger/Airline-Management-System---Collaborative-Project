package com.airline.airlinemanagementsystem2.service;

import com.airline.airlinemanagementsystem2.dto.BookingRequestDto;
import com.airline.airlinemanagementsystem2.dto.BookingResponseDto;
import com.airline.airlinemanagementsystem2.entity.Booking;
import com.airline.airlinemanagementsystem2.entity.Flight;
import com.airline.airlinemanagementsystem2.entity.User;
import com.airline.airlinemanagementsystem2.repository.BookingRepository;
import com.airline.airlinemanagementsystem2.repository.FlightRepository;
import com.airline.airlinemanagementsystem2.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private FlightRepository flightRepository;

    @Autowired
    private UserRepository userRepository;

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
    public BookingResponseDto createBooking(BookingRequestDto bookingRequestDto) {

        Optional<User> user = userRepository.findById(bookingRequestDto.getUserId());

        if(user == null){
            return null;
        }

        Booking booking = new Booking();
        booking.setUser(user.get());
        booking.setPnr(bookingRequestDto.getPnr());
        booking.setBookedAt(bookingRequestDto.getBookedAt());
        booking.setTotalAmount(bookingRequestDto.getTotalAmount());
        booking.setStatus("BOOKED");
        booking.setTickets(bookingRequestDto.getTickets());
        booking.setPayment(bookingRequestDto.getPayment());
        booking.setBookedAt(LocalDateTime.now());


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