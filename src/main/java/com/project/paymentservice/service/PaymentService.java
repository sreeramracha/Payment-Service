package com.project.paymentservice.service;


import com.project.paymentservice.gateways.RazorpayGateway;
import com.project.paymentservice.repositories.PaymentRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepo paymentRepo;
    private final RazorpayGateway razorpayGateway;

}