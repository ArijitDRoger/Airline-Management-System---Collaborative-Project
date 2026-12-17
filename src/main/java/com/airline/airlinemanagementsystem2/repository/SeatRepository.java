package com.airline.airlinemanagementsystem2.repository;

import com.airline.airlinemanagementsystem2.entity.Seat;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SeatRepository extends JpaRepository<Seat,Long> {
    List<Seat> findByAircraftId(Long aircraftId);
}

