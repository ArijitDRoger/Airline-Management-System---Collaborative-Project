package com.airline.airlinemanagementsystem2.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserRequestDto {
    private long id;
    @NotBlank(message = "The name should not be blank")
    @Size(min = 2, max = 35, message = "Name should be within 2 characters to 35 characters")
    private String name;
    @NotBlank(message = "Email is required")
    @Email(
            regexp = "^[a-zA-Z0-9_!#$%&'*+/=?`{|}~^.-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$",
            message = "Please provide a valid email address"
    )
    private String email;
    @NotBlank(message = "Password is required")
    @Size(min = 6, max = 16, message = "Password length should be between 6 to 16 characters")
    private String password;
    private String role;
    //Mark
    private boolean deleted;
}
