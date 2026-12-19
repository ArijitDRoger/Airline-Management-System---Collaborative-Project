package com.airline.airlinemanagementsystem2.repository;

import com.airline.airlinemanagementsystem2.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TicketRepository extends JpaRepository<Ticket,Long> {
    List<Ticket> findByFlightFlightIdAndStatus(long flightId, String status);

    @Query("select t.seat.id from Ticket t where t.flight.flightId = :flightId and t.status = 'BOOKED'")
    List<Long> findTakenSeatIds(@Param("flightId") long flightId);

    Ticket findTicketByBookingId(long bookingId);
}
