package com.airline.airlinemanagementsystem2.dto;

import com.airline.airlinemanagementsystem2.entity.User;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class PassengerResponseDto {
    private Long id;
    private String fullName;
    private LocalDate dateOfBirth;
    private String passportNo;
}
