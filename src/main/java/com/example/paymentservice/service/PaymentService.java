package com.example.paymentservice.service;

import com.example.paymentservice.paymentgateway.PaymentGateway;
import com.stripe.exception.StripeException;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private PaymentGateway paymentGateway;

    public PaymentService(PaymentGateway paymentGateway) {
        this.paymentGateway = paymentGateway;
    }

    public String initiatePayment(String orderId, Long amount) throws StripeException {
        return paymentGateway.GeneratePaymentLink(orderId,amount);
    }
}
