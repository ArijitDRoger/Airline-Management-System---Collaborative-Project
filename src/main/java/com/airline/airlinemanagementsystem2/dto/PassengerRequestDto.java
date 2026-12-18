package com.airline.airlinemanagementsystem2.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter

public class PassengerRequestDto {
    private String fullName;
    private LocalDate dateOfBirth;
    private String passportNo;
//    private User user;
}
