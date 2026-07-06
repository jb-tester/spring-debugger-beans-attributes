package com.mytests.spring.springdebuggerbeansattributes.lazy;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;


@Configuration
public class LazyBeanConfiguration {
    @Bean
    @Lazy
    public LBean2 lbean2() {
        return new LBean2();
    }
    @Bean
    public LBean3 lbean3() {
        return new LBean3();
    }
}
