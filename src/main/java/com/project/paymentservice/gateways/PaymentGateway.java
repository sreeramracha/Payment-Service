package com.project.paymentservice.gateways;


import com.project.paymentservice.models.Payment;

public interface PaymentGateway {

    String name();

    GatewayLink createLink(Payment payment);

    GatewayState fetchState(Payment payment);
}