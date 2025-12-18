package com.ecoalis.model;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestTP2XML {
    public static void main(String[] args) {

        ApplicationContext context =
                new ClassPathXmlApplicationContext("applicationContext.xml");

        // DemandeConge -> autowiring byType
        DemandeConge d1 = (DemandeConge) context.getBean("demandeConge");
        System.out.println("Autowiring byType (DemandeConge) : " + d1);

        // DemandeCongeSansModificateurs -> autowiring constructor
        DemandeCongeSansModificateurs d2 =
                (DemandeCongeSansModificateurs) context.getBean("demandeCongeSansModificateurs");
        System.out.println("Autowiring constructor (DemandeCongeSansModificateurs) : " + d2);
    }
}
