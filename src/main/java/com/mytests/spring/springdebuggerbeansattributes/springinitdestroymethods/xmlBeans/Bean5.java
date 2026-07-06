package com.mytests.spring.springdebuggerbeansattributes.springinitdestroymethods.xmlBeans;


public class Bean5 {

    String id;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
    // invoked explicitly by init-method
    public void init() {
        System.out.println("bean5 xml init-method....");
    }

    // not invoked
    public void close() {
        System.out.println("bean5 default-name destroy method....");
    }
}
