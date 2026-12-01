package com.example.demo.dto;

import com.example.demo.entity.PaymentType;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;

@Getter
@Setter
public class PaymentResponse
{
    private PaymentType payment_type;
    private String payment_status;
}
