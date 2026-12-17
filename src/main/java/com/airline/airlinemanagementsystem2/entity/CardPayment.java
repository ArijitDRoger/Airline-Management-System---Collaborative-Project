package com.airline.airlinemanagementsystem2.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@DiscriminatorValue("CARD")
public class CardPayment extends Payment {

    @Column(name = "card_last_four_digits")
    private String cardLastFourDigits;
}