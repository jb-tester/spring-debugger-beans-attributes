package com.mytests.spring.springdebuggerbeansattributes.springinitdestroymethods.beanMethods.beans;

/**
 * *
 * <p>Created by Irina on 5/22/2026.</p>
 * *
 */
public class Bean1 {

    String id;

    public String getId() {
        return this.id;
    }

    public Bean1(String id) {
        this.id = id;
    }

    private String bean1Init() {
        System.out.println("bean1 @Bean#initMethod....");
        return "bean1Init";
    }

    private void bean1Destroy() {
        System.out.println("bean1 @Bean#destroyMethod....");
    }
}