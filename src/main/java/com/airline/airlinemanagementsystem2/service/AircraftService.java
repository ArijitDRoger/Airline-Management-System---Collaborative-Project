package com.airline.airlinemanagementsystem2.service;

import com.airline.airlinemanagementsystem2.dto.AircraftRequestDto;
import com.airline.airlinemanagementsystem2.dto.AircraftResponseDto;
import com.airline.airlinemanagementsystem2.entity.Aircraft;
import com.airline.airlinemanagementsystem2.repository.AircraftRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AircraftService {

    @Autowired
    AircraftRepository aircraftRepository;

    private Aircraft mapToEntity(AircraftRequestDto aircraftRequestDto){
        Aircraft aircraft = new Aircraft();
        aircraft.setRegistrationNo(aircraftRequestDto.getRegistrationNo());
        aircraft.setModel(aircraftRequestDto.getModel());

        return aircraft;
    }

    private AircraftResponseDto mapToResponse(Aircraft aircraft){
        AircraftResponseDto aircraftResponseDto = new AircraftResponseDto();
        aircraftResponseDto.setRegistrationNo(aircraft.getRegistrationNo());
        aircraftResponseDto.setModel(aircraft.getModel());

        return aircraftResponseDto;
    }

    // Create Aircraft
    public AircraftResponseDto createAircraft(AircraftRequestDto aircraftRequestDto){
        Aircraft aircraft = mapToEntity(aircraftRequestDto);

        aircraftRepository.save(aircraft);

        AircraftResponseDto aircraftResponseDto = mapToResponse(aircraft);

        return aircraftResponseDto;
    }

}
