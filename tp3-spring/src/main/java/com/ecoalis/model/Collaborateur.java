package com.ecoalis.model;

import org.apache.commons.lang.builder.ToStringBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Collaborateur {

    @Value("SAADA") // nom par défaut
    private String nom;

    @Value("Cirta") // prénom par défaut
    private String prenom;

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this);
    }
}
