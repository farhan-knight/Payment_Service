package com.example.paymentservice.controllers;


import com.example.paymentservice.dtos.InitiatePaymentRequestDto;
import com.example.paymentservice.service.PaymentService;
import com.stripe.exception.StripeException;
import org.springframework.web.bind.annotation.*;

@RestController()
@RequestMapping("/payments")
public class PaymentController {

    private PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/")
    public String initiatePayment(@RequestBody InitiatePaymentRequestDto request) throws StripeException {
        return paymentService.initiatePayment(request.getOrderId(),request.getAmount());
    }
}
