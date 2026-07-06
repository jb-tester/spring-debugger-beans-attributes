package com.mytests.spring.springdebuggerbeansattributes.proxies;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.repository.core.support.RepositoryMethodInvocationListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@Transactional
public class TransactionalService {


    private final MyEntityRepository myEntityRepository;

    public TransactionalService(MyEntityRepository myEntityRepository) {
        this.myEntityRepository = myEntityRepository;
    }

    @Transactional
    public void add() {
        myEntityRepository.save(new MyEntity());
    }

    ;
}
