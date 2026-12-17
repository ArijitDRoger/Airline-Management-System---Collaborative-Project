package com.airline.airlinemanagementsystem2.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    @Column(unique = true)
    private String email;
    private String password;
    private String role;
    // Mark
    private boolean deleted;

//    private List<Booking> bookings;
    @JsonIgnore
    @OneToMany(mappedBy = "user")
    List<Booking> bookings;
}
