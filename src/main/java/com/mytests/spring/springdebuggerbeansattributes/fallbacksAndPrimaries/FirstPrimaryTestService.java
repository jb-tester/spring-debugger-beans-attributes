package com.mytests.spring.springdebuggerbeansattributes.fallbacksAndPrimaries;

import org.springframework.stereotype.Service;

@Service
public class FirstPrimaryTestService implements PrimaryTestService {

    @Override
    public String getId() {
        return "PrimaryTestService_1";
    }
}


    