package com.mytests.spring.springdebuggerbeansattributes.proxies;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class MyEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String columnOne;
    private String columnTwo;
    private int columnThree;

    public MyEntity() {

    }

}
