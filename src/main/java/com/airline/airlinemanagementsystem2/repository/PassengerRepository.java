package com.airline.airlinemanagementsystem2.repository;

import com.airline.airlinemanagementsystem2.dto.PassengerResponseDto;
import com.airline.airlinemanagementsystem2.entity.Passenger;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PassengerRepository extends JpaRepository<Passenger, Long> {

    List<Passenger> findByUserId(int userId);
    List<Passenger> findByUserIdAndDeletedIsFalse(Long userId);
    PassengerResponseDto findByUserIdAndIdAndDeletedIsFalse(Long userId, Long id);

}
