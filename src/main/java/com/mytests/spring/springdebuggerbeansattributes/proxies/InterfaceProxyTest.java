package com.mytests.spring.springdebuggerbeansattributes.proxies;


import org.springframework.context.annotation.ProxyType;
import org.springframework.context.annotation.Proxyable;
import org.springframework.objenesis.SpringObjenesis;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

public interface InterfaceProxyTest {

    @Transactional
    String getId();
}

@Service
@Proxyable(value = ProxyType.INTERFACES, interfaces = InterfaceProxyTest.class)
class InterfaceProxyTestImpl implements InterfaceProxyTest {

    @Override
    public String getId() {
        return "InterfaceProxyTest_1";
    }
}