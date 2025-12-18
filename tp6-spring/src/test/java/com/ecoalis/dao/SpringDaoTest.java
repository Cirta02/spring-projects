package com.ecoalis.dao;

import com.ecoalis.config.JpaConfig;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;
import org.springframework.transaction.annotation.Transactional;

@SpringJUnitConfig(classes = JpaConfig.class)
@Transactional
public abstract class SpringDaoTest {

    @Autowired
    private DBUnitDataLoader dataLoader;

    @BeforeEach
    public void initData() throws Exception {
        dataLoader.load();
    }
}
