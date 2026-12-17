package com.airline.airlinemanagementsystem2.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserResponseDto {
    private long id;
    private String name;
    private String email;
    private String role;
}
