package com.airline.airlinemanagementsystem2.controller;

import com.airline.airlinemanagementsystem2.dto.PaymentResponseDto;
import com.airline.airlinemanagementsystem2.dto.UpiPaymentResponseDto;
import com.airline.airlinemanagementsystem2.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@CrossOrigin(
        origins = {"http://localhost:5173", "http://127.0.0.1:5173"},
        methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT,
                RequestMethod.PATCH, RequestMethod.DELETE, RequestMethod.OPTIONS}
)
@RequestMapping("/payment")
public class PaymentController {

    @Autowired
    PaymentService paymentService;

    @PostMapping("/upipayment/user/{userId}/booking/{bookingId}")
    public ResponseEntity<Map<String,Object>> createPayment(@RequestBody UpiPaymentResponseDto dto, @PathVariable long userId, @PathVariable long bookingId){
        UpiPaymentResponseDto upiPaymentResponseDto = paymentService.createPayment(dto, userId, bookingId);

        Map<String,Object> response = new HashMap<>();
        response.put("message","Payment Done!");
        response.put("UpiPayment",upiPaymentResponseDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

}
