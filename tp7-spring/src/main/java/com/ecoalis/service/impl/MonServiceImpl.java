package com.ecoalis.service.impl;

import java.util.logging.Logger;

import org.springframework.stereotype.Service;

import com.ecoalis.service.MonService;

@Service
public class MonServiceImpl implements MonService {

    private static final Logger log =
            Logger.getLogger(MonServiceImpl.class.getName());

    @Override
    public void doSomething() {
        log.info("je suis dans MonServiceImpl");
    }
}
