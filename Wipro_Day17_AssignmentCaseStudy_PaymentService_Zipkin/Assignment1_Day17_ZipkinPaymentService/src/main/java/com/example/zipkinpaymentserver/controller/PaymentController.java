package com.example.zipkinpaymentserver.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payment")
public class PaymentController {
	private static final Logger log = LoggerFactory.getLogger(PaymentController.class);

    @PostMapping
    public String processPayment(@RequestBody String order) {
        log.info("Payment Service: Processing payment for {}", order);

        try {
            Thread.sleep(120); // simulate payment delay
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        log.info("Payment Service: Payment successful for {}", order);
        return "Payment processed successfully for " + order;
    }
}


