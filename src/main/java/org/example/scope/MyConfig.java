package org.example.scope;

import org.springframework.context.annotation.Bean;

public class MyConfig {
 
    @Bean
    public AccountRepository accountRepository() {
        System.out.println("Creating AccountRepository bean...");
        return new JdbcAccountRepository();
    }
 
    @Bean
    public TransferServiceImpl transferService() {
        TransferServiceImpl service = new TransferServiceImpl();
        return service;
    }
 
    @Bean
    public AccountService accountService() {
        return new AccountServiceImpl(accountRepository());
    }
}