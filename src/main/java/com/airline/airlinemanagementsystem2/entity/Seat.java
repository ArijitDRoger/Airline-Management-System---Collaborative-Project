package com.airline.airlinemanagementsystem2.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"aircraft_id", "seat_no"}))
public class Seat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "seat_id")
    private Long id;

    @Column(name = "seat_no", nullable = false)
    private String seatNo;            // e.g. 12A

    @Column(name = "cabin_class")
    private String cabinClass;        // ECONOMY, BUSINESS

    @Column(name = "is_available")
    private boolean isAvailable = true;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "aircraft_id")
    private Aircraft aircraft;
}