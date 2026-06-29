package org.example.jdkproxy;

public class PaymentImpl implements Payment {

    @Override
    public void pay() {
        System.out.println("Pay method called");
    }
}
