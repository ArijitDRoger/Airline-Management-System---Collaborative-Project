package com.airline.airlinemanagementsystem2.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserRequestDto {
    private long id;
    private String name;
    private String email;
    private String password;
    private String role;
    //Mark
    private boolean deleted;
}
