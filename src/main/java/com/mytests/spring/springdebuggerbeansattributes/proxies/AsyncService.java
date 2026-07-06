package com.mytests.spring.springdebuggerbeansattributes.proxies;

import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.stereotype.Service;

@Async
@Service
public class AsyncService {

    @Async
    public void foo() {
    }


}

@Configuration
@EnableAsync
class AsyncConfiguration {

}