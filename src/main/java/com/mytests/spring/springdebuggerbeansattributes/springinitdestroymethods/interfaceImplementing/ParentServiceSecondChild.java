package com.mytests.spring.springdebuggerbeansattributes.springinitdestroymethods.interfaceImplementing;

import org.springframework.stereotype.Service;

@Service
public class ParentServiceSecondChild implements ParentService {
    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("service4_2 InitializingBean.afterPropertiesSet");
    }

    @Override
    public void destroy() throws Exception {
        System.out.println("service4_2 DisposableBean.destroy");
    }
    @Override
    public String getId() {
        return "ParentServiceFirstChild";
    }
}
