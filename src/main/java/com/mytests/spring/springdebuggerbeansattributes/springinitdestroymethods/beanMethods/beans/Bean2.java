package com.mytests.spring.springdebuggerbeansattributes.springinitdestroymethods.beanMethods.beans;


// destroy method is not detected
public class Bean2 {

    String id;

    public String getId() {
        return this.id;
    }

    public Bean2(String id) {
        this.id = id;
    }

    private void bean2Init1() {
        System.out.println("bean2 @Bean#initMethod 1...");
    }
    private void bean2Init2() {
        System.out.println("bean2 @Bean#initMethod 2...");
    }

    // invoked implicitly by default name
    public void shutdown() {
        System.out.println("bean2 is to be destroyed...");
    }
}    