package com.ecoalis.service;

import com.ecoalis.model.Collaborateur;
import com.ecoalis.model.Periode;
import com.ecoalis.model.DemandeConge;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DemandeCongeServiceMock {

    public List<DemandeConge> listerDemandes() {

        List<DemandeConge> list = new ArrayList<>();

        Collaborateur c = new Collaborateur("SAADA", "Cirta");
        Periode p = new Periode("2025-01-01", 10);

        DemandeConge d1 = new DemandeConge(c, p, 1);
        DemandeConge d2 = new DemandeConge(c, p, 2);

        list.add(d1);
        list.add(d2);

        return list;
    }
}
