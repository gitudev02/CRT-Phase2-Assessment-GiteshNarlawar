package com.example.PostTest.submission.Q13;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class PaymentClient {

    private final RestTemplate restTemplate;

    public PaymentClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @CircuitBreaker(name = "payment-service", fallbackMethod = "payFallback")
    public PaymentResponse pay(PaymentRequest req) {
        return restTemplate.postForObject(
            "http://payment-service/api/payments",
            req,
            PaymentResponse.class
        );
    }

    public PaymentResponse payFallback(PaymentRequest req, Throwable t) {
        PaymentResponse r = new PaymentResponse();
        r.setStatus("DEFAULT");
        r.setMessage("payment-service unavailable");
        return r;
    }
}

