package com.mytests.spring.springdebuggerbeansattributes.springinitdestroymethods.beanMethods;

import com.mytests.spring.springdebuggerbeansattributes.springinitdestroymethods.beanMethods.beans.Bean1;
import com.mytests.spring.springdebuggerbeansattributes.springinitdestroymethods.beanMethods.beans.Bean2;
import com.mytests.spring.springdebuggerbeansattributes.springinitdestroymethods.beanMethods.beans.Bean3;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;


@Configuration
public class BeansConfig {
    @Bean(initMethod = "bean1Init", destroyMethod = "bean1Destroy")
    public Bean1 bean1() {
        return new Bean1("Bean1 bean1");
    }

    @Bean(initMethod = "bean2Init2")
    public Bean2 bean2() {
        return new Bean2("Bean2 bean2");
    }

    @Bean
    public Bean3 bean3() {
        return new Bean3("Bean3 bean3");
    }
}
