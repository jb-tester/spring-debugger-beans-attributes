package com.mytests.spring.springdebuggerbeansattributes.fallbacksAndPrimaries;

import org.springframework.stereotype.Service;

@Service
public class SecondFallbackTestService implements FallbackTestService {

    @Override
    public String getId() {
        return "FallbackTestService_2";
    }
}