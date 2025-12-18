package com.ecoalis.model_annotations;

import org.apache.commons.lang.builder.ToStringBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class DemandeConge {

    @Autowired
    @Qualifier("c")
    private Collaborateur collaborateur;

    @Autowired
    private Periode periode;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this);
    }

}