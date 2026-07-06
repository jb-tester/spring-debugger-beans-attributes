package com.mytests.spring.springdebuggerbeansattributes.lazy;

import org.springframework.context.annotation.Lazy;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/lazy")
public class LazyBeansController {


    private final LazyService lazyService;
    private final InsertedLasyService insertedLasyService;
    private final LBean1 lbean1;
    private final LBean2 lbean2;
    private final LBean3 insertedLazyBean;

    public LazyBeansController(LazyService lazyService,
                               @Lazy InsertedLasyService insertedLasyService,
                               LBean1 lbean1,
                               LBean2 lbean2,
                               @Lazy LBean3 insertedLazyBean) {
        this.lazyService = lazyService;
        this.lbean1 = lbean1;
        this.insertedLasyService = insertedLasyService;
        this.insertedLazyBean = insertedLazyBean;
        this.lbean2 = lbean2;
    }

    @GetMapping("/")
    public String getAll() {
        System.out.println(insertedLasyService);
        System.out.println(insertedLazyBean);
        return "lazy";

    }


}