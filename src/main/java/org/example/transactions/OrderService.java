package org.example.transactions;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderService {

    private final PaymentService paymentService;

    public OrderService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @Transactional
    public void processOrder() {
        // Outer transaction starts here
        System.out.println("Processing order...");
        paymentService.processPayment(); // Calls a method with REQUIRES_NEW
        System.out.println("Order processed.");
        // Outer transaction ends here
    }
}