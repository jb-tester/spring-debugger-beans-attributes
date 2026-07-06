package com.mytests.spring.springdebuggerbeansattributes.springinitdestroymethods.interfaceImplementing;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;


public interface ParentService extends InitializingBean, DisposableBean {
    String getId();
}
