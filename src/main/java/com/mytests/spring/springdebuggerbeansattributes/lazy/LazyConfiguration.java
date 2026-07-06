package com.mytests.spring.springdebuggerbeansattributes.lazy;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;


@Configuration
@Lazy
public class LazyConfiguration {

    @Bean
    public LBean1 lbean1() {
        return new LBean1();
    }
}
