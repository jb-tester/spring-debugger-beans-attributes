package com.mytests.spring.springdebuggerbeansattributes.springinitdestroymethods.interfaceImplementing;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

// no init/destroy methods in inlays
@Component
public class ServiceImplementingInterfaces implements InitializingBean, DisposableBean {
    @Value("serviceImplementingInterfaces")
    String id;

    public String getId() {
        return id;
    }
    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("service3 InitializingBean.afterPropertiesSet");
    }

    @Override
    public void destroy() throws Exception {
        System.out.println("service3 DisposableBean.destroy");
    }
}
