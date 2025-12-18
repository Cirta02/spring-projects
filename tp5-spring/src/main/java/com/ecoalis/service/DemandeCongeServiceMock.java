package com.ecoalis.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.ecoalis.model.DemandeConge;

@Service
public class DemandeCongeServiceMock {

    private static List<DemandeConge> demandes = new ArrayList<>();

    public void addDemandeConge(DemandeConge dc) {
        dc.setNumero(demandes.size() + 1); // auto-incrément
        demandes.add(dc);
    }

    public List<DemandeConge> getAllDemandes() {
        return demandes;
    }

    public DemandeConge getDemandeConge(int ddcId) {
        return demandes.stream()
                .filter(d -> d.getNumero() == ddcId)
                .findFirst()
                .orElse(null);
    }
}
