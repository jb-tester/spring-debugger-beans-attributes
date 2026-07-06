package com.mytests.spring.springdebuggerbeansattributes.springinitdestroymethods.interfaceImplementing;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;


public class BeanImplementingInterfaces implements InitializingBean, DisposableBean {
    @Override
    public void destroy() throws Exception {
        System.out.println("bean DisposableBean.destroy");
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("bean InitializingBean.afterPropertiesSet");
    }

    public String getId() {
            return "bean6";
    }
}
