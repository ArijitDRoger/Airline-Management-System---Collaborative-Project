package com.airline.airlinemanagementsystem2.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Airport {

    @Id
    @Column(name = "airport_code", length = 10)
    private String airportCode;

    private String name;

    @Embedded
    private Location location;
}