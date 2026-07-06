package com.mytests.spring.springdebuggerbeansattributes.springinitdestroymethods.annotations;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

// init/destroy methods are not present in inlays
@Service
public class ServiceWithFewAnnotatedMethods {

    @Value("serviceWithFewAnnotatedMethods")
    String id;

    public String getId() {
        return id;
    }

    @PostConstruct
    public void init1() {
        System.out.println("service2 @PostConstruct 1...");
    }

    @PostConstruct
    public void init2() {
        System.out.println("service2 @PostConstruct 2...");
    }

    @PreDestroy
    public void close1() {
        System.out.println("service2 @PreDestroy 1...");
    }

    @PreDestroy
    public void close2() {
        System.out.println("service2 @PreDestroy 2...");
    }
}
