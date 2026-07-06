package com.mytests.spring.springdebuggerbeansattributes.fallbacksAndPrimaries;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.HashMap;
import java.util.Map;


@RestController
@RequestMapping("/fallbacksAndPrimaries")
public class FallbacksAndPrimariesTestController {


    private final Bean1 bean1;
    private final Bean2 bean2;
    private final Bean3 bean3;
    private final FallbackTestService fallbackTestService;
    private final PrimaryTestService primaryTestService;

    public FallbacksAndPrimariesTestController(Bean1 bean1, Bean2 bean2, FallbackTestService fallbackTestService, PrimaryTestService primaryTestService, Bean3 bean3) {
        this.bean1 = bean1;
        this.bean2 = bean2;
        this.bean3 = bean3;
        this.fallbackTestService = fallbackTestService;
        this.primaryTestService = primaryTestService;
    }

    @GetMapping
    Map<String, String> checkFallbacksAndPrimaries(){
        Map<String, String> map = new HashMap<>();
        map.put("bean1", bean1.getId());
        map.put("bean2", bean2.getId());
        map.put("bean3", bean3.getId());
        map.put("fallbackTestService", fallbackTestService.getId());
        map.put("primaryTestService", primaryTestService.getId());
        return map;
    }
}
