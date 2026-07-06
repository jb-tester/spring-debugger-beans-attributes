package com.mytests.spring.springdebuggerbeansattributes.fallbacksAndPrimaries;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Fallback;
import org.springframework.context.annotation.Primary;


@Configuration
public class FallbackAndPrimaryBeansConfiguration {

    // @Fallback beans test:

    @Bean
    @Fallback
    public Bean1 myBean11() {
        return new Bean1("Bean1 myBean11: i have @Fallback annotation ");
    }

    @Bean
    @Fallback
    public Bean1 myBean12() {
        return new Bean1("myBean12: i have @Fallback annotation");
    }

    @Bean
    public Bean1 myBean13() {
        return new Bean1("myBean13: i don't have @Fallback annotation");
    }

    @Bean
    @Fallback
    public Bean1 myBean14() {
        return new Bean1("myBean14: i have @Fallback annotation");
    }

    // @Primary beans test:


    @Bean
    public Bean2 myBean20() {
        return new Bean2("Bean2 myBean20: i don't have @Primary annotation");
    }

    @Bean
    @Primary
    public Bean2 myBean21() {
        return new Bean2("Bean2 myBean21: i have @Primary annotation");
    }

    @Bean
    public Bean2 myBean22() {
        return new Bean2("Bean2 myBean22: i don't have @Primary annotation");
    }

    // defaultCandidate test:

    @Bean(defaultCandidate = false)
    public Bean3 myBean31() {
        return new Bean3("Bean3 myBean31: i have #defaultCandidate = false");
    }

    @Bean
    public Bean3 myBean32() {
        return new Bean3("Bean3 myBean32: i'm default");
    }

    @Bean(defaultCandidate = false)
    public Bean3 myBean33() {
        return new Bean3("Bean3 myBean33: i have defaultCandidate = false");
    }

}
