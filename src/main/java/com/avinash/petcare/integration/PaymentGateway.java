package com.avinash.petcare.integration;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class PaymentGateway {

    public String processPayment(String userId, double amount) {
        log.info("Processing payment for user {} amount {}", userId, amount);
        
        // Simulate payment processing
        String transactionId = "TXN-" + System.currentTimeMillis();
        
        log.info("Payment successful: {}", transactionId);
        return transactionId;
    }
}
