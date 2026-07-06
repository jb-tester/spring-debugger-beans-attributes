package com.mytests.spring.springdebuggerbeansattributes.springinitdestroymethods.xmlBeans;


import jakarta.annotation.PostConstruct;

public class Bean4 {

    String id;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    private void bean4Init() {
        System.out.println("bean4 xml init-method....");
    }
    @PostConstruct
    private void bean4Init2() {
        System.out.println("bean4  @PostConstruct....");
    }
    private void bean4Destroy() {
        System.out.println("bean4 xml destroy-method....");
    }
}
