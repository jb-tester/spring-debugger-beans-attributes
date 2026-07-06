package com.mytests.spring.springdebuggerbeansattributes.fallbacksAndPrimaries;

import org.springframework.stereotype.Service;

@Service
public class ThirdPrimaryTestService implements PrimaryTestService {

    @Override
    public String getId() {
        return "PrimaryTestService_3";
    }
}