package org.example.transactions;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PaymentService {
 
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void processPayment() {
        // New transaction starts here
        System.out.println("Processing payment...");
        // New transaction ends here
    }
}