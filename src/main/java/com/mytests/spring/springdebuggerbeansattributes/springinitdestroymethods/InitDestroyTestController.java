package com.mytests.spring.springdebuggerbeansattributes.springinitdestroymethods;

import com.mytests.spring.springdebuggerbeansattributes.springinitdestroymethods.annotations.ServiceWithFewAnnotatedMethods;
import com.mytests.spring.springdebuggerbeansattributes.springinitdestroymethods.annotations.ServiceWithPostPreMethods;
import com.mytests.spring.springdebuggerbeansattributes.springinitdestroymethods.beanMethods.beans.Bean1;
import com.mytests.spring.springdebuggerbeansattributes.springinitdestroymethods.beanMethods.beans.Bean2;
import com.mytests.spring.springdebuggerbeansattributes.springinitdestroymethods.beanMethods.beans.Bean3;
import com.mytests.spring.springdebuggerbeansattributes.springinitdestroymethods.interfaceImplementing.BeanImplementingInterfaces;
import com.mytests.spring.springdebuggerbeansattributes.springinitdestroymethods.interfaceImplementing.ParentService;
import com.mytests.spring.springdebuggerbeansattributes.springinitdestroymethods.interfaceImplementing.ServiceImplementingInterfaces;
import com.mytests.spring.springdebuggerbeansattributes.springinitdestroymethods.xmlBeans.Bean4;
import com.mytests.spring.springdebuggerbeansattributes.springinitdestroymethods.xmlBeans.Bean5;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/initDestroyMethods")
class InitDestroyTestController {


    private final Bean1 bean1;
    private final Bean2 bean2;
    private final Bean3 bean3;
    private final Bean4 bean4;
    private final Bean5 bean5;
    private final ServiceWithFewAnnotatedMethods serviceWithFewAnnotatedMethods;
    private final ServiceWithPostPreMethods serviceWithPostPreMethods;
    private final ServiceImplementingInterfaces serviceImplementingInterfaces;
    private final ParentService parentServiceFirstChild;
    private final ParentService parentServiceSecondChild;
    private final BeanImplementingInterfaces beanImplementingInterfaces;

    InitDestroyTestController(Bean1 bean1, Bean2 bean2, Bean3 bean3, Bean4 bean4, Bean5 bean5, ServiceWithFewAnnotatedMethods serviceWithFewAnnotatedMethods, ServiceWithPostPreMethods serviceWithPostPreMethods, ServiceImplementingInterfaces serviceImplementingInterfaces, ParentService parentServiceFirstChild, ParentService parentServiceSecondChild, BeanImplementingInterfaces beanImplementingInterfaces) {
        this.bean1 = bean1;
        this.bean2 = bean2;
        this.bean3 = bean3;
        this.bean4 = bean4;
        this.bean5 = bean5;
        this.serviceWithFewAnnotatedMethods = serviceWithFewAnnotatedMethods;
        this.serviceWithPostPreMethods = serviceWithPostPreMethods;
        this.serviceImplementingInterfaces = serviceImplementingInterfaces;
        this.parentServiceFirstChild = parentServiceFirstChild;
        this.parentServiceSecondChild = parentServiceSecondChild;
        this.beanImplementingInterfaces = beanImplementingInterfaces;
    }

    @GetMapping
    public ResponseEntity<String> getAll() {
        String rez;
        rez = bean1.getId() + ", \n" + bean2.getId() + ", \n" + bean3.getId() + ", \n" + bean4.getId() + ", \n" + bean5.getId() + ", \n" + beanImplementingInterfaces.getId() + ", \n"
                + serviceWithPostPreMethods.getId() + ", \n" + serviceImplementingInterfaces.getId() + ", \n" + parentServiceFirstChild.getId() + ", \n" + parentServiceSecondChild.getId() + ", \n" + serviceWithFewAnnotatedMethods.getId();
        return ResponseEntity.ok(rez);
        
    }
}
