package com.example.paymentservice.paymentgateway;

import com.stripe.exception.StripeException;

public interface PaymentGateway {

    String GeneratePaymentLink(String orderId, Long amount) throws StripeException;
}
