package org.example.jdkproxy;

import java.lang.reflect.Proxy;

public class Main {

    static void main() {

        Payment target = new PaymentImpl();

        Payment proxy = (Payment) Proxy.newProxyInstance(
                Payment.class.getClassLoader(),
                new Class[]{Payment.class},
                new LoggingInvocationHandler(target)
        );

        proxy.pay();
    }
}
