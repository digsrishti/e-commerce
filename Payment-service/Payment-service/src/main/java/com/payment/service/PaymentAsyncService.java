package com.payment.service;

import com.payment.model.PaymentResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
@Service
public class PaymentAsyncService {
    private final RestTemplate restTemplate;
    private final Executor executor;

    public PaymentAsyncService(RestTemplate restTemplate, Executor executor) {
        this.restTemplate = restTemplate;
        this.executor = executor;
    }

    public CompletableFuture<PaymentResponse> makePaymentAsync(double amount)
    {
        return CompletableFuture.supplyAsync(()->
                restTemplate.postForObject(
                        "http://localhost:8083/payments/pay?amount=" + amount,
                        null,
                        PaymentResponse.class

                ),executor
            ) .exceptionally(ex->
            new PaymentResponse(false,"Payment service unavailable"));
    }
}
