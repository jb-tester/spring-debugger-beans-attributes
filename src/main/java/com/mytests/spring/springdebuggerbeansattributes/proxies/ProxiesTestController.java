package com.mytests.spring.springdebuggerbeansattributes.proxies;

import com.mytests.spring.springdebuggerbeansattributes.lazy.InsertedLasyService;
import com.mytests.spring.springdebuggerbeansattributes.lazy.LazyService;
import org.springframework.aop.support.AopUtils;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;


@RestController
@RequestMapping("/proxies")
public class ProxiesTestController {


    private final TransactionalService transactionalService;
    private final MyEntityRepository myEntityRepository;
    private final CacheableService cacheableService;
    private final LazyService lazyService;
    private final InsertedLasyService insertedLasyService;
    private final AsyncService asyncService;
    private final InterfaceProxyTest interfaceProxyTest;
   // private final InterfaceProxyTestImpl interfaceProxyTestImpl;

    public ProxiesTestController(TransactionalService transactionalService,
                                 MyEntityRepository myEntityRepository,
                                 CacheableService cacheableService,
                                 LazyService lazyService,
                                 @Lazy InsertedLasyService insertedLasyService,
                                 AsyncService asyncService,
                                 InterfaceProxyTest interfaceProxyTest
                             //  ,  InterfaceProxyTestImpl interfaceProxyTestImpl
    ) {
        this.transactionalService = transactionalService;
        this.myEntityRepository = myEntityRepository;
        this.lazyService = lazyService;
        this.asyncService = asyncService;
        this.cacheableService = cacheableService;
        this.insertedLasyService = insertedLasyService;
        this.interfaceProxyTest = interfaceProxyTest;
      //  this.interfaceProxyTestImpl = interfaceProxyTestImpl;
        System.out.println("-- information about lazily inserted bean:");
        System.out.println("insertedLasyService.getClass(): " + insertedLasyService.getClass());
        System.out.println("implemented interfaces: " + Arrays.toString(insertedLasyService.getClass().getInterfaces()));
        System.out.println("isAopProxy? " + AopUtils.isAopProxy(insertedLasyService));
        System.out.println("isJdkDynamicProxy? " + AopUtils.isJdkDynamicProxy(insertedLasyService));
        System.out.println("isCglibProxy? " + AopUtils.isCglibProxy(insertedLasyService));
        System.out.println("isCglibProxyClass? " + org.springframework.util.ClassUtils.isCglibProxyClass(insertedLasyService.getClass()));
        System.out.println("-------------------------------------------");
    }

    @GetMapping("/")
    public String getAll() {
        System.out.println(insertedLasyService);
        return "";

    }


}