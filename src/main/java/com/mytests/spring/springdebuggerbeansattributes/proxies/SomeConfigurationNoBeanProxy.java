package com.mytests.spring.springdebuggerbeansattributes.proxies;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration(proxyBeanMethods = false)
class SomeConfigurationNoBeanProxy {

    @Bean
    Foo2 foo2() {
        return new Foo2(bar2());
    }

    @Bean
    Bar2 bar2() {
        return new Bar2();
    }
}
class Foo2 {
    public Foo2(Bar2 bar2) {}
}
class Bar2 {}