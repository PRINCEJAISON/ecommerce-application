package com.example.demo.dto;

import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;

@Getter
@Setter
public class PaymentResponse
{
    private String payment_type;
    private String payment_status;
}
