package com.mytests.spring.springdebuggerbeansattributes.fallbacksAndPrimaries;

import org.springframework.context.annotation.Fallback;
import org.springframework.stereotype.Service;

@Service
@Fallback
public class FirstFallbackTestService implements FallbackTestService {

    @Override
    public String getId() {
        return "FallbackTestService_1";
    }
}


    