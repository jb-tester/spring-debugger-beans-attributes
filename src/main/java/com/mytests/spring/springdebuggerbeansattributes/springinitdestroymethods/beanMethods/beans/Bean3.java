package com.mytests.spring.springdebuggerbeansattributes.springinitdestroymethods.beanMethods.beans;

// destroy method is not detected
public class Bean3 {

    String id;

    public String getId() {
        return this.id;
    }

    public Bean3(String id) {
        this.id = id;
    }

   // not invoked:
   public void init() {
       System.out.println("bean3 not invoked method");
   }
   // invoked implicitly by default name
    public void close() {
        System.out.println("bean3 close() method...");
    }
}