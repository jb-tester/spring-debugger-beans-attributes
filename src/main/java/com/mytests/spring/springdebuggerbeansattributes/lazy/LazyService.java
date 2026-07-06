package com.mytests.spring.springdebuggerbeansattributes.lazy;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

@Lazy
@Service
public class LazyService {

    @Lazy(true)
    public void boo() {
    }

    ;
}
