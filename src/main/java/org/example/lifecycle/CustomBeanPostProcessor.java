package org.example.lifecycle;

import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.stereotype.Component;
import org.example.scope.AccountService;

@Component
public class CustomBeanPostProcessor implements BeanPostProcessor {

    @Override
    public Object postProcessBeforeInitialization(Object bean, String beanName) {
        if (bean instanceof AccountService) {
            System.out.println("Before Initialization: Modifying " + beanName);
        }
        return bean;
    }
 
    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName) {
        if (bean instanceof AccountService) {
            System.out.println("After Initialization: Modifying " + beanName);
        }
        return bean;
    }
}