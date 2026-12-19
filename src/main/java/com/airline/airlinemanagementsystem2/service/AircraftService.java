package com.airline.airlinemanagementsystem2.service;

import com.airline.airlinemanagementsystem2.dto.AircraftRequestDto;
import com.airline.airlinemanagementsystem2.dto.AircraftResponseDto;
import com.airline.airlinemanagementsystem2.entity.Aircraft;
import com.airline.airlinemanagementsystem2.entity.Seat;
import com.airline.airlinemanagementsystem2.repository.AircraftRepository;
import com.airline.airlinemanagementsystem2.repository.SeatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AircraftService {

    @Autowired
    AircraftRepository aircraftRepository;

    @Autowired
    SeatRepository seatRepository;

    private Aircraft mapToEntity(AircraftRequestDto aircraftRequestDto){
        Aircraft aircraft = new Aircraft();
        aircraft.setRegistrationNo(aircraftRequestDto.getRegistrationNo());
        aircraft.setModel(aircraftRequestDto.getModel());

        return aircraft;
    }

    private AircraftResponseDto mapToResponse(Aircraft aircraft, int seatCount){
        AircraftResponseDto aircraftResponseDto = new AircraftResponseDto();
        aircraftResponseDto.setRegistrationNo(aircraft.getRegistrationNo());
        aircraftResponseDto.setModel(aircraft.getModel());
        aircraftResponseDto.setSeatCount(seatCount);

        return aircraftResponseDto;
    }

    // Create Aircraft
    public AircraftResponseDto createAircraft(AircraftRequestDto aircraftRequestDto){
        Aircraft aircraft = mapToEntity(aircraftRequestDto);
        aircraftRepository.save(aircraft);

        int rows = aircraftRequestDto.getRows();
        int cols = aircraftRequestDto.getCols();

        for(int i = 1; i <= rows; i++){
            for (int j = 65; j < 65+cols; j++){
                Seat seat = new Seat();
                seat.setAircraft(aircraft);
                seat.setCabinClass("ECONOMY");
                seat.setSeatNo(i+""+(char)j);
                seatRepository.save(seat);
            }
        }

        return mapToResponse(aircraft, rows*cols);
    }

}
