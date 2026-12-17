package com.airline.airlinemanagementsystem2.repository;

import com.airline.airlinemanagementsystem2.entity.Booking;
import com.airline.airlinemanagementsystem2.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

//    Optional<Booking> findByBookingId(long id);
    List<Booking> findByUserId(Long bookingId);

    Booking findByUserIdAndId(long userId, long bookingId);

    Optional<Booking> findByPnr(String pnr);

    List<Booking> id(Long id);
}