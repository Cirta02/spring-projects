package com.ecoalis.model;

import org.apache.commons.lang.builder.ToStringBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Periode {

    @Value("2026-01-01") // date de début par défaut
    private String dateDebut;

    @Value("10") // nombre de jours par défaut
    private int nbJours;

    public String getDateDebut() {
        return dateDebut;
    }

    public int getNbJours() {
        return nbJours;
    }

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this);
    }
}
