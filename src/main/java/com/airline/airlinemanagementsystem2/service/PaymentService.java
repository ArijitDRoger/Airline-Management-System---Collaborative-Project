package com.airline.airlinemanagementsystem2.service;

import com.airline.airlinemanagementsystem2.dto.PaymentResponseDto;
import com.airline.airlinemanagementsystem2.dto.UpiPaymentResponseDto;
import com.airline.airlinemanagementsystem2.entity.Booking;
import com.airline.airlinemanagementsystem2.entity.UpiPayment;
import com.airline.airlinemanagementsystem2.entity.User;
import com.airline.airlinemanagementsystem2.repository.BookingRepository;
import com.airline.airlinemanagementsystem2.repository.PaymentRepository;
import com.airline.airlinemanagementsystem2.repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

@Service
public class PaymentService {

    @Autowired
    PaymentRepository paymentRepository;
    @Autowired
    UserRepository userRepository;
    @Autowired
    BookingRepository bookingRepository;

    ModelMapper modelMapper = new ModelMapper();

    // create payment
    public UpiPaymentResponseDto createPayment(UpiPaymentResponseDto upiPaymentResponseDto, long userId, long bookingId){
        Optional<User> user = userRepository.findById(userId);
        List<Booking> bookings = bookingRepository.findByUserId(user.get().getId());

        UpiPayment upiPayment = new UpiPayment();
        for(Booking booking : bookings){
            if(booking.getId() == bookingId){
                upiPayment.setUpiId(upiPaymentResponseDto.getUpiId());
                upiPayment.setId(upiPaymentResponseDto.getId());
                upiPayment.setAmount(upiPaymentResponseDto.getAmount());
                upiPayment.setStatus(upiPaymentResponseDto.getStatus());
                upiPayment.setPaidAt(LocalDateTime.now());
                upiPayment.setBooking(booking);
            }
        }

        paymentRepository.save(upiPayment);

        return modelMapper.map(upiPayment,UpiPaymentResponseDto.class);
    }

    public UpiPayment createPaymentFromBooking(Booking booking){
        Scanner sc = new Scanner(System.in);

        UpiPayment upiPayment = new UpiPayment();
                upiPayment.setUpiId(sc.next());
                upiPayment.setAmount(booking.getTotalAmount());
                upiPayment.setStatus(booking.getStatus());
                upiPayment.setPaidAt(LocalDateTime.now());
                upiPayment.setBooking(booking);


        paymentRepository.save(upiPayment);

        return upiPayment;
    }

}
