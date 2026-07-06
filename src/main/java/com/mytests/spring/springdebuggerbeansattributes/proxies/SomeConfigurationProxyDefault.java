package com.mytests.spring.springdebuggerbeansattributes.proxies;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
class SomeConfigurationProxyDefault {

    @Bean
    Foo1 foo1() {
        return new Foo1(bar1());
    }

    @Bean
    Bar1 bar1() {
        return new Bar1();
    }
}

class Foo1 {

    private final Bar1 bar1;

    public Foo1(Bar1 bar1) {
        this.bar1 = bar1;
    }
}
class Bar1 {}