package com.ecoalis.model_annotations;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestTP2Annotations {
    public static void main(String[] args) {

        ApplicationContext context =
                new ClassPathXmlApplicationContext("applicationContext-annotations.xml");

        // Autowiring annotation par type
        DemandeConge d1 = (DemandeConge) context.getBean("demandeConge");
        System.out.println("Autowiring annotation (DemandeConge) : " + d1);

        // Autowiring annotation constructeur
        DemandeCongeSansModificateurs d2 =
                (DemandeCongeSansModificateurs) context.getBean("demandeCongeSansModificateurs");
        System.out.println("Autowiring annotation (DemandeCongeSansModificateurs) : " + d2);
    }
}
