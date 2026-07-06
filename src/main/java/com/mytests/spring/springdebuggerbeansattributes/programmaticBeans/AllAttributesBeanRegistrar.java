package com.mytests.spring.springdebuggerbeansattributes.programmaticBeans;

import org.springframework.beans.factory.BeanRegistrar;
import org.springframework.beans.factory.BeanRegistry;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.core.env.Environment;

public class AllAttributesBeanRegistrar implements BeanRegistrar {

    @Override
    public void register(BeanRegistry registry, Environment environment) {
        registry.registerBean( B0.class, customiser ->{
            //customiser.notAutowirable();
            customiser.description("B0 bean w/o name");
        });
        registry.registerBean("programmaticBeanB1", B1.class);
        registry.registerBean("programmaticBeanB2", B2.class, customizer -> {
            customizer.lazyInit();
            customizer.prototype();
            customizer.primary();
            customizer.order(0);
            customizer.supplier(
                    ctx -> new B2("B2") {
                    });
        });
        registry.registerBean("programmaticBeanB3", B3.class,
                customizer -> {
                    // customizer.backgroundInit(); // inject lazily!
                    customizer.fallback();
                    customizer.supplier(
                            context -> new B3(
                                    context.bean(B1.class)));
                });

    }
}
class B0 {

}
class B1 {
}

class B2 {
    String id;

    B2(String id) {
        this.id = id;
    }
}

class B3 {
    B1 beanB1;

    B3(B1 beanB1) {
        this.beanB1 = beanB1;
    }
}

@Configuration
@Import(AllAttributesBeanRegistrar.class)
class AllAttributesBeanRegistrarBeansRegistrarConfiguration {

}      