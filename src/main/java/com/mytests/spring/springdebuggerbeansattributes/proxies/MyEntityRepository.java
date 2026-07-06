package com.mytests.spring.springdebuggerbeansattributes.proxies;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;


public interface MyEntityRepository extends CrudRepository<MyEntity, Integer> {

    List<MyEntity> findAll();

    @Query("select e from MyEntity e")
    List<MyEntity> customQuery(@Param("") String arg);
}
