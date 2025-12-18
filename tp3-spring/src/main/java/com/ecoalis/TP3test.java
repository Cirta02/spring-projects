package com.ecoalis;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.ecoalis.service.DemandeCongeService;

public class TP3test {

    public TP3test() {

    }

    private void go() {
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

        DemandeCongeService demandeCongeService = (DemandeCongeService) context.getBean("demandeCongeServiceImpl");

        System.out.println(demandeCongeService.getDemandeEnCours());
    }

    public static void main(String[] args) {
        new TP3test().go();
    }
}