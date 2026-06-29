package org.example.lifecycle;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class MyBean implements InitializingBean {
 
    @PostConstruct
    public void postConstructInit() {
        System.out.println("PostConstruct called");
    }
 
    @Override
    public void afterPropertiesSet() {
        System.out.println("afterPropertiesSet called");
    }

    @Bean(initMethod = "customInit")
    public void customInit() {
        System.out.println("Custom init-method called");
    }
}