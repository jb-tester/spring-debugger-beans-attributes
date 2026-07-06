package com.mytests.spring.springdebuggerbeansattributes.fallbacksAndPrimaries;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary
public class SecondPrimaryTestService implements PrimaryTestService {

    @Override
    public String getId() {
        return "PrimaryTestService_2";
    }
}