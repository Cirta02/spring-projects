package com.ecoalis.model;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestTP1 {

    public static void main(String[] args) {

        ApplicationContext context =
                new ClassPathXmlApplicationContext("applicationContext.xml");

        // Injection par setters
        DemandeConge d1 = (DemandeConge) context.getBean("demandeConge");
        System.out.println(d1);

        DemandeConge d2 = (DemandeConge) context.getBean("demandeConge");
        System.out.println(d2);

        // Injection par constructeur
        DemandeCongeSansModificateurs d3 =
                (DemandeCongeSansModificateurs) context.getBean("demandeCongeSansModificateurs");

        System.out.println("Injection par constructor : " + d3);
    }
}
