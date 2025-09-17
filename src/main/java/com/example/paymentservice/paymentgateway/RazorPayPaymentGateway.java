package com.example.paymentservice.paymentgateway;


import org.springframework.stereotype.Service;

@Service
public class RazorPayPaymentGateway implements PaymentGateway{
    @Override
    public String GeneratePaymentLink(String orderId, Long amount) {
        return null;
    }
}
