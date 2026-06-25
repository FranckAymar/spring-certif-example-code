package org.example.scope;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

class MainApp {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(MyConfig.class);
 
        TransferService transferService = context.getBean(TransferService.class);
        AccountService accountService = context.getBean(AccountService.class);
 
        context.close();
    }
}