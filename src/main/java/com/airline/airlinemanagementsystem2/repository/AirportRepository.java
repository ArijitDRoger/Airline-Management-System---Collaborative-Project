package com.airline.airlinemanagementsystem2.repository;

import com.airline.airlinemanagementsystem2.entity.Airport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AirportRepository extends JpaRepository<Airport,String> {
}
