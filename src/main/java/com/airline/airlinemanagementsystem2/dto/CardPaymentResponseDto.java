package com.airline.airlinemanagementsystem2.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CardPaymentResponseDto extends PaymentResponseDto{

    private String cardLastFourDigits;

}
