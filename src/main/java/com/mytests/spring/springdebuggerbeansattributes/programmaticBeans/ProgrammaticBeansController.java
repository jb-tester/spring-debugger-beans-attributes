package com.mytests.spring.springdebuggerbeansattributes.programmaticBeans;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;


@RestController
@RequestMapping("/programmaticBeans")
public class ProgrammaticBeansController {

    private final B1 programmaticBeanB1;
    private final B2 programmaticBeanB2;
    private final B3 programmaticBeanB3;
    private final B0 b0;

    public ProgrammaticBeansController(B1 programmaticBeanB1, B2 programmaticBeanB2, B3 programmaticBeanB3, B0 b0) {
        this.programmaticBeanB1 = programmaticBeanB1;
        this.programmaticBeanB2 = programmaticBeanB2;
        this.programmaticBeanB3 = programmaticBeanB3;
        this.b0 = b0;
    }

    @GetMapping("/")
    public ResponseEntity<String> test() {
        return ResponseEntity.ok("Hello World");
    }
}
