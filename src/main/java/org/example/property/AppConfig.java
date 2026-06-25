package org.example.property;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.example.scope.AccountService;

@Configuration
@PropertySource("classpath:custom.properties")
public class AppConfig {
 
    @Value("${custom.property}")
    private String customProperty;
 
    @Bean
    public AccountService myBean() {
        System.out.println("Custom Property: " + customProperty);
        return new AccountService();
    }
}