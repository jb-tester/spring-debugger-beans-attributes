package com.mytests.spring.springdebuggerbeansattributes.springinitdestroymethods.interfaceImplementing;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * *
 * <p>Created by Irina on 5/25/2026.</p>
 * *
 */
@Configuration
public class BeanConfiguration {


    @Bean
    public BeanImplementingInterfaces bean6() {
        return new BeanImplementingInterfaces();
    }
}
