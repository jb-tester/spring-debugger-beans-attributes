package com.mytests.spring.springdebuggerbeansattributes.springinitdestroymethods.annotations;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

// no init/destroy methods in inlays
@Service
public class ServiceWithPostPreMethods {
    @Value("serviceWithPostPreMethods")
    String id;

    public String getId() {
        return id;
    }

    @PostConstruct
    public void init() {
        System.out.println("service1 @PostConstruct...");
    }

    @PreDestroy
    public void cleanup() {
        System.out.println("service1 @PreDestroy...");
    }
}
