package com.ecoalis.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Controller;

@Controller
public abstract class ParentController {

    @Autowired
    protected MessageSource message;
}
