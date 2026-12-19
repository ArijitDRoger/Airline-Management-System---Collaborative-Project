package com.airline.airlinemanagementsystem2.service;

import com.airline.airlinemanagementsystem2.dto.PassengerRequestDto;
import com.airline.airlinemanagementsystem2.dto.PassengerResponseDto;
import com.airline.airlinemanagementsystem2.entity.Passenger;
import com.airline.airlinemanagementsystem2.entity.User;
import com.airline.airlinemanagementsystem2.repository.PassengerRepository;
import com.airline.airlinemanagementsystem2.repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class PassengerService {

    ModelMapper modelMapper = new ModelMapper();

    @Autowired
    UserRepository userRepository;

    @Autowired
    PassengerRepository passengerRepository;

    //Create Passenger
    public PassengerResponseDto createPassenger(PassengerRequestDto passengerRequestDto, long userId){

        Passenger passenger = new Passenger();
        Optional<User> curUser = userRepository.findById(userId);

        passenger.setFullName(passengerRequestDto.getFullName());
        passenger.setDateOfBirth(passengerRequestDto.getDateOfBirth());
        passenger.setPassportNo(passengerRequestDto.getPassportNo());
        passenger.setUser(curUser.get());

        passengerRepository.save(passenger);

        return modelMapper.map(passenger,PassengerResponseDto.class);
    }

    //Get Passenger By id
    public PassengerResponseDto getPassengerById(long userId, long passengerId){
        Optional<Passenger> passenger = passengerRepository.findByUserIdAndIdAndDeletedIsFalse(userId, passengerId);

        return modelMapper.map(passenger.get(), PassengerResponseDto.class);
    }

    //Get all Passenger
    public List<PassengerResponseDto> getAllPassenger(long userId){

        List<Passenger> passengers = passengerRepository.findByUserIdAndDeletedIsFalse(userId);;

        List<PassengerResponseDto> passengerResponseDtos= new ArrayList<>();

        for (Passenger passenger : passengers){
            PassengerResponseDto passengerResponseDto = new PassengerResponseDto();
            passengerResponseDto.setId(passenger.getId());
            passengerResponseDto.setFullName(passenger.getFullName());
            passengerResponseDto.setDateOfBirth(passenger.getDateOfBirth());
            passengerResponseDto.setPassportNo(passenger.getPassportNo());

            passengerResponseDtos.add(passengerResponseDto);
        }

        return passengerResponseDtos;
    }

    //Update Passenger
    public PassengerResponseDto updatePassenger(PassengerRequestDto updatePassengerDto, long userId, long passengerId){

        Optional<Passenger> passenger = passengerRepository.findByUserIdAndIdAndDeletedIsFalse(userId, passengerId);

        if (updatePassengerDto.getFullName() != null) passenger.get().setFullName(updatePassengerDto.getFullName());
        if (updatePassengerDto.getDateOfBirth() != null) passenger.get().setDateOfBirth(updatePassengerDto.getDateOfBirth());
        if (updatePassengerDto.getPassportNo() != null) passenger.get().setPassportNo(updatePassengerDto.getPassportNo());

        passengerRepository.save(passenger.get());

        return modelMapper.map(passenger.get(), PassengerResponseDto.class);
    }

    //Delete Passenger by ID (Soft)
    public String deletePassengerSoft(long userId, long passengerId){
        if(passengerId <= 0) return "<--Invalid Id-->";
        Optional<Passenger> passenger = passengerRepository.findByUserIdAndIdAndDeletedIsFalse(userId, passengerId);
        if (passenger.isEmpty()) return "<--Passenger Not Found-->";

        passenger.get().setDeleted(true);
        passengerRepository.save(passenger.get());

        return "<--Deleted(Soft) Successfully-->";
    }

    //Delete Passenger by ID (Hard)
    public String deletePassenger(long userId,long  passengerId){
        if(passengerId <= 0) return "<--Invalid Id-->";
        Optional<Passenger> passenger = passengerRepository.findByUserIdAndIdAndDeletedIsFalse(userId, passengerId);
        if (passenger.isEmpty()) return "<--Passenger Not Found-->";

        passengerRepository.delete(passenger.get());

        return "<--Deleted Successfully-->";
    }
}
