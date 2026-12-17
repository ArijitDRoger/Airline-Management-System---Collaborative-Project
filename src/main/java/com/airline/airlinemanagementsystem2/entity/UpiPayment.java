package com.airline.airlinemanagementsystem2.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@DiscriminatorValue("UPI")
public class UpiPayment extends Payment {

    @Column(name = "upi_id")
    private String upiId;
}